package com.movieapp.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java. nio.charset.StandardCharsets;
import java.util. ArrayList;
import java.util. List;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.movieapp.dao.CacheDAO;
import com.movieapp.model.Category;
import com.movieapp.model.Country;
import com.movieapp.model.EpisodeItem;
import com.movieapp.model.Movie;
import com.movieapp.model.MovieDetail;
import com.movieapp.model.ServerEpisode;

public class MovieApiService {
    private static final String BASE_URL = "https://phimapi.com";
    private static final String IMAGE_BASE_URL = "https://phimimg.com/";
    private static final int CACHE_DURATION_MINUTES = 30;
    private final CacheDAO cacheDAO;
    private final Gson gson;

    public MovieApiService() {
        this.cacheDAO = new CacheDAO();
        this. gson = new Gson();
    }

    // Lấy phim mới cập nhật
    public JsonObject getLatestMovies(int page) {
        String cacheKey = "latest_movies_page_" + page;
        String cachedData = cacheDAO. getCache(cacheKey);

        if (cachedData != null) {
            return JsonParser.parseString(cachedData).getAsJsonObject();
        }

        String url = BASE_URL + "/danh-sach/phim-moi-cap-nhat? page=" + page;
        String response = makeHttpRequest(url);

        if (response != null) {
            cacheDAO.setCache(cacheKey, response, "latest_movies", CACHE_DURATION_MINUTES);
            return JsonParser.parseString(response).getAsJsonObject();
        }
        return null;
    }

    // Lấy chi tiết phim - trả về JsonObject
    public JsonObject getMovieDetail(String slug) {
        String cacheKey = "movie_detail_" + slug;
        String cachedData = cacheDAO. getCache(cacheKey);

        if (cachedData != null) {
            return JsonParser.parseString(cachedData).getAsJsonObject();
        }

        String url = BASE_URL + "/phim/" + slug;
        String response = makeHttpRequest(url);

        if (response != null) {
            cacheDAO.setCache(cacheKey, response, "movie_detail", CACHE_DURATION_MINUTES * 2);
            return JsonParser.parseString(response).getAsJsonObject();
        }
        return null;
    }

    // Lấy chi tiết phim - trả về MovieDetail object
    public MovieDetail getMovieDetailParsed(String slug) {
        System.out.println("getMovieDetailParsed - slug: " + slug);

        JsonObject response = getMovieDetail(slug);
        if (response == null) {
            System.out.println("getMovieDetailParsed - response is NULL");
            return null;
        }

        System.out.println("getMovieDetailParsed - response status: " + response.has("status"));

        // API có thể trả về movie trong "movie" hoặc trong "data. item"
        JsonObject movieJson = null;
        JsonArray episodesJson = null;

        if (response.has("movie")) {
            movieJson = response.getAsJsonObject("movie");
            if (response.has("episodes")) {
                episodesJson = response.getAsJsonArray("episodes");
            }
        } else if (response.has("data")) {
            // API v2 format
            JsonObject data = response.getAsJsonObject("data");
            if (data.has("item")) {
                movieJson = data.getAsJsonObject("item");
            }
        }

        if (movieJson == null) {
            System.out.println("getMovieDetailParsed - movieJson is NULL");
            return null;
        }

        System.out. println("getMovieDetailParsed - parsing movie: " + getStringOrNull(movieJson, "name"));

        MovieDetail movie = new MovieDetail();

        // Basic info
        movie.setId(getStringOrNull(movieJson, "_id"));
        movie.setName(getStringOrNull(movieJson, "name"));
        movie. setSlug(getStringOrNull(movieJson, "slug"));
        movie.setOriginName(getStringOrNull(movieJson, "origin_name"));
        movie.setPosterUrl(fixImageUrl(getStringOrNull(movieJson, "poster_url")));
        movie.setThumbUrl(fixImageUrl(getStringOrNull(movieJson, "thumb_url")));
        movie.setYear(getIntOrZero(movieJson, "year"));
        movie.setStatus(getStringOrNull(movieJson, "status"));
        movie. setEpisodeCurrent(getStringOrNull(movieJson, "episode_current"));
        movie.setQuality(getStringOrNull(movieJson, "quality"));
        movie.setLang(getStringOrNull(movieJson, "lang"));
        movie.setTime(getStringOrNull(movieJson, "time"));
        movie. setContent(getStringOrNull(movieJson, "content"));
        movie. setType(getStringOrNull(movieJson, "type"));
        movie. setTrailerUrl(getStringOrNull(movieJson, "trailer_url"));

        // Categories
        if (movieJson.has("category") && movieJson.get("category"). isJsonArray()) {
            List<Category> categories = new ArrayList<>();
            for (JsonElement el : movieJson.getAsJsonArray("category")) {
                JsonObject catObj = el.getAsJsonObject();
                Category cat = new Category();
                cat. setId(getStringOrNull(catObj, "id"));
                cat.setName(getStringOrNull(catObj, "name"));
                cat. setSlug(getStringOrNull(catObj, "slug"));
                categories.add(cat);
            }
            movie.setCategories(categories);
        }

        // Countries
        if (movieJson.has("country") && movieJson.get("country").isJsonArray()) {
            List<Country> countries = new ArrayList<>();
            for (JsonElement el : movieJson.getAsJsonArray("country")) {
                JsonObject countryObj = el.getAsJsonObject();
                Country country = new Country();
                country.setId(getStringOrNull(countryObj, "id"));
                country.setName(getStringOrNull(countryObj, "name"));
                country.setSlug(getStringOrNull(countryObj, "slug"));
                countries.add(country);
            }
            movie.setCountries(countries);
        }

        // Actors
        if (movieJson.has("actor") && movieJson.get("actor").isJsonArray()) {
            List<String> actors = new ArrayList<>();
            for (JsonElement el : movieJson.getAsJsonArray("actor")) {
                if (! el.isJsonNull()) {
                    actors.add(el. getAsString());
                }
            }
            movie.setActors(actors);
        }

        // Directors
        if (movieJson.has("director") && movieJson.get("director").isJsonArray()) {
            List<String> directors = new ArrayList<>();
            for (JsonElement el : movieJson.getAsJsonArray("director")) {
                if (!el.isJsonNull()) {
                    directors.add(el.getAsString());
                }
            }
            movie. setDirectors(directors);
        }

        // Episodes - từ response chính hoặc từ movieJson
        if (episodesJson == null && movieJson.has("episodes") && movieJson.get("episodes"). isJsonArray()) {
            episodesJson = movieJson.getAsJsonArray("episodes");
        }

        if (episodesJson != null) {
            List<ServerEpisode> serverEpisodes = new ArrayList<>();
            for (JsonElement serverEl : episodesJson) {
                JsonObject serverObj = serverEl.getAsJsonObject();
                ServerEpisode server = new ServerEpisode();
                server.setServerName(getStringOrNull(serverObj, "server_name"));

                List<EpisodeItem> episodes = new ArrayList<>();
                if (serverObj.has("server_data") && serverObj.get("server_data").isJsonArray()) {
                    for (JsonElement epEl : serverObj.getAsJsonArray("server_data")) {
                        JsonObject epObj = epEl.getAsJsonObject();
                        EpisodeItem ep = new EpisodeItem();
                        ep.setName(getStringOrNull(epObj, "name"));
                        ep.setSlug(getStringOrNull(epObj, "slug"));
                        ep.setFilename(getStringOrNull(epObj, "filename"));
                        ep.setLinkEmbed(getStringOrNull(epObj, "link_embed"));
                        ep.setLinkM3u8(getStringOrNull(epObj, "link_m3u8"));
                        episodes.add(ep);
                    }
                }
                server.setEpisodes(episodes);
                serverEpisodes.add(server);
            }
            movie.setEpisodes(serverEpisodes);
            System.out.println("getMovieDetailParsed - episodes count: " + serverEpisodes.size());
        }

        return movie;
    }

    // Tìm kiếm phim
    public JsonObject searchMovies(String keyword, int page) {
        try {
            String encodedKeyword = URLEncoder.encode(keyword, StandardCharsets.UTF_8. toString());
            String cacheKey = "search_" + encodedKeyword + "_page_" + page;
            String cachedData = cacheDAO. getCache(cacheKey);

            if (cachedData != null) {
                return JsonParser.parseString(cachedData).getAsJsonObject();
            }

            String url = BASE_URL + "/v1/api/tim-kiem?keyword=" + encodedKeyword + "&page=" + page;
            String response = makeHttpRequest(url);

            if (response != null) {
                cacheDAO.setCache(cacheKey, response, "search", CACHE_DURATION_MINUTES);
                return JsonParser.parseString(response).getAsJsonObject();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Lấy danh sách phim theo loại
    public JsonObject getMoviesByType(String type, int page) {
        String cacheKey = "type_" + type + "_page_" + page;
        String cachedData = cacheDAO.getCache(cacheKey);

        if (cachedData != null) {
            return JsonParser.parseString(cachedData). getAsJsonObject();
        }

        String url = BASE_URL + "/v1/api/danh-sach/" + type + "?page=" + page;
        String response = makeHttpRequest(url);

        if (response != null) {
            cacheDAO.setCache(cacheKey, response, "movie_type", CACHE_DURATION_MINUTES);
            return JsonParser. parseString(response).getAsJsonObject();
        }
        return null;
    }

    // Lấy phim theo thể loại
    public JsonObject getMoviesByCategory(String category, int page) {
        String cacheKey = "category_" + category + "_page_" + page;
        String cachedData = cacheDAO.getCache(cacheKey);

        if (cachedData != null) {
            return JsonParser.parseString(cachedData).getAsJsonObject();
        }

        String url = BASE_URL + "/v1/api/the-loai/" + category + "?page=" + page;
        String response = makeHttpRequest(url);

        if (response != null) {
            cacheDAO.setCache(cacheKey, response, "category", CACHE_DURATION_MINUTES);
            return JsonParser. parseString(response).getAsJsonObject();
        }
        return null;
    }

    // Lấy phim theo quốc gia
    public JsonObject getMoviesByCountry(String country, int page) {
        String cacheKey = "country_" + country + "_page_" + page;
        String cachedData = cacheDAO.getCache(cacheKey);

        if (cachedData != null) {
            return JsonParser.parseString(cachedData). getAsJsonObject();
        }

        String url = BASE_URL + "/v1/api/quoc-gia/" + country + "?page=" + page;
        String response = makeHttpRequest(url);

        if (response != null) {
            cacheDAO.setCache(cacheKey, response, "country", CACHE_DURATION_MINUTES);
            return JsonParser. parseString(response).getAsJsonObject();
        }
        return null;
    }

    // Lấy danh sách thể loại
    public List<Category> getCategoryList() {
        String cacheKey = "all_categories";
        String cachedData = cacheDAO.getCache(cacheKey);
        String jsonData = cachedData;

        if (jsonData == null) {
            String url = BASE_URL + "/the-loai";
            jsonData = makeHttpRequest(url);
            if (jsonData != null) {
                cacheDAO.setCache(cacheKey, jsonData, "categories", CACHE_DURATION_MINUTES * 60);
            }
        }

        List<Category> categories = new ArrayList<>();
        if (jsonData != null) {
            try {
                JsonArray jsonArray = JsonParser.parseString(jsonData).getAsJsonArray();
                for (JsonElement element : jsonArray) {
                    JsonObject obj = element.getAsJsonObject();
                    Category cat = new Category();
                    cat.setId(getStringOrNull(obj, "_id"));
                    cat.setName(getStringOrNull(obj, "name"));
                    cat.setSlug(getStringOrNull(obj, "slug"));
                    categories.add(cat);
                }
            } catch (Exception e) {
                e. printStackTrace();
            }
        }
        return categories;
    }

    // Lấy danh sách quốc gia
    public List<Country> getCountryList() {
        String cacheKey = "all_countries";
        String cachedData = cacheDAO.getCache(cacheKey);
        String jsonData = cachedData;

        if (jsonData == null) {
            String url = BASE_URL + "/quoc-gia";
            jsonData = makeHttpRequest(url);
            if (jsonData != null) {
                cacheDAO.setCache(cacheKey, jsonData, "countries", CACHE_DURATION_MINUTES * 60);
            }
        }

        List<Country> countries = new ArrayList<>();
        if (jsonData != null) {
            try {
                JsonArray jsonArray = JsonParser.parseString(jsonData). getAsJsonArray();
                for (JsonElement element : jsonArray) {
                    JsonObject obj = element.getAsJsonObject();
                    Country country = new Country();
                    country.setId(getStringOrNull(obj, "_id"));
                    country.setName(getStringOrNull(obj, "name"));
                    country.setSlug(getStringOrNull(obj, "slug"));
                    countries.add(country);
                }
            } catch (Exception e) {
                e. printStackTrace();
            }
        }
        return countries;
    }

    // HTTP Request helper
    private String makeHttpRequest(String urlString) {
        try {
            System.out.println("HTTP Request: " + urlString);
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url. openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);

            int responseCode = conn.getResponseCode();
            System.out.println("HTTP Response Code: " + responseCode);

            if (responseCode == 200) {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                return response.toString();
            }
        } catch (Exception e) {
            System.err.println("HTTP Request Error: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // Parse movie list
    public List<Movie> parseMovieList(JsonArray items) {
        List<Movie> movies = new ArrayList<>();
        if (items != null) {
            for (JsonElement element : items) {
                JsonObject obj = element.getAsJsonObject();
                Movie movie = new Movie();
                movie.setId(getStringOrNull(obj, "_id"));
                movie.setName(getStringOrNull(obj, "name"));
                movie.setSlug(getStringOrNull(obj, "slug"));
                movie.setOriginName(getStringOrNull(obj, "origin_name"));
                movie.setPosterUrl(fixImageUrl(getStringOrNull(obj, "poster_url")));
                movie.setThumbUrl(fixImageUrl(getStringOrNull(obj, "thumb_url")));
                movie.setYear(getIntOrZero(obj, "year"));
                movie.setStatus(getStringOrNull(obj, "status"));
                movie.setEpisodeCurrent(getStringOrNull(obj, "episode_current"));
                movie.setQuality(getStringOrNull(obj, "quality"));
                movie.setLang(getStringOrNull(obj, "lang"));
                movies.add(movie);
            }
        }
        return movies;
    }

    // Fix image URL
    private String fixImageUrl(String imageUrl) {
        if (imageUrl == null || imageUrl.isEmpty()) {
            return null;
        }
        if (imageUrl.startsWith("http://") || imageUrl.startsWith("https://")) {
            return imageUrl;
        }
        if (imageUrl.startsWith("//")) {
            return "https:" + imageUrl;
        }
        if (imageUrl.startsWith("upload/") || imageUrl.startsWith("/upload/")) {
            String path = imageUrl.startsWith("/") ? imageUrl. substring(1) : imageUrl;
            return IMAGE_BASE_URL + path;
        }
        return IMAGE_BASE_URL + imageUrl;
    }

    private String getStringOrNull(JsonObject obj, String key) {
        if (obj. has(key) && ! obj.get(key).isJsonNull()) {
            return obj. get(key).getAsString();
        }
        return null;
    }

    private int getIntOrZero(JsonObject obj, String key) {
        if (obj.has(key) && !obj.get(key).isJsonNull()) {
            try {
                return obj.get(key).getAsInt();
            } catch (Exception e) {
                return 0;
            }
        }
        return 0;
    }
}
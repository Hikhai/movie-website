package com. movieapp.servlet;

import java.io.IOException;
import java.util.List;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.movieapp. model.Category;
import com.movieapp.model.Country;
import com.movieapp. model.Movie;
import com.movieapp.service.MovieApiService;

import jakarta.servlet.ServletException;
import jakarta.servlet. annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet. http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "HomeServlet", urlPatterns = {"", "/home", "/index"})
public class HomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MovieApiService movieApiService;

    @Override
    public void init() throws ServletException {
        super.init();
        movieApiService = new MovieApiService();
        System.out.println("HomeServlet initialized!");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("HomeServlet doGet called!");

        try {
            // Lấy phim mới cập nhật
            JsonObject latestResponse = movieApiService.getLatestMovies(1);
            if (latestResponse != null && latestResponse.has("items")) {
                JsonArray items = latestResponse.getAsJsonArray("items");
                List<Movie> latestMovies = movieApiService. parseMovieList(items);
                request.setAttribute("latestMovies", latestMovies);
                System.out.println("Latest movies loaded: " + latestMovies.size());
            }

            // Lấy phim bộ
            JsonObject seriesResponse = movieApiService.getMoviesByType("phim-bo", 1);
            if (seriesResponse != null && seriesResponse.has("data")) {
                JsonObject data = seriesResponse.getAsJsonObject("data");
                if (data.has("items")) {
                    JsonArray items = data.getAsJsonArray("items");
                    List<Movie> seriesMovies = movieApiService. parseMovieList(items);
                    request.setAttribute("seriesMovies", seriesMovies);
                }
            }

            // Lấy phim lẻ
            JsonObject singleResponse = movieApiService.getMoviesByType("phim-le", 1);
            if (singleResponse != null && singleResponse. has("data")) {
                JsonObject data = singleResponse.getAsJsonObject("data");
                if (data.has("items")) {
                    JsonArray items = data.getAsJsonArray("items");
                    List<Movie> singleMovies = movieApiService.parseMovieList(items);
                    request.setAttribute("singleMovies", singleMovies);
                }
            }

            // Lấy hoạt hình
            JsonObject animeResponse = movieApiService.getMoviesByType("hoat-hinh", 1);
            if (animeResponse != null && animeResponse.has("data")) {
                JsonObject data = animeResponse.getAsJsonObject("data");
                if (data.has("items")) {
                    JsonArray items = data. getAsJsonArray("items");
                    List<Movie> animeMovies = movieApiService.parseMovieList(items);
                    request.setAttribute("animeMovies", animeMovies);
                }
            }

            // Lấy danh sách thể loại - SỬ DỤNG LIST
            List<Category> categories = movieApiService.getCategoryList();
            request.setAttribute("categories", categories);
            System.out.println("Categories loaded: " + categories.size());

            // Lấy danh sách quốc gia - SỬ DỤNG LIST
            List<Country> countries = movieApiService.getCountryList();
            request.setAttribute("countries", countries);
            System.out.println("Countries loaded: " + countries.size());

        } catch (Exception e) {
            System.err.println("Error in HomeServlet: " + e. getMessage());
            e.printStackTrace();
        }

        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
    }
}
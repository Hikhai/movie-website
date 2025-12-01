package com.movieapp.model;

import java.util.List;

public class Movie {
    private String id;
    private String name;
    private String slug;
    private String originName;
    private String posterUrl;
    private String thumbUrl;
    private int year;
    private String status;
    private String episodeCurrent;
    private String quality;
    private String lang;
    private String time;
    private String content;
    private String type;
    private String trailerUrl;
    private List<Category> categories;
    private List<Country> countries;
    private List<Episode> episodes;
    private MovieTmdb tmdb;

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this. slug = slug; }

    public String getOriginName() { return originName; }
    public void setOriginName(String originName) { this.originName = originName; }

    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }

    public String getThumbUrl() { return thumbUrl; }
    public void setThumbUrl(String thumbUrl) { this.thumbUrl = thumbUrl; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getEpisodeCurrent() { return episodeCurrent; }
    public void setEpisodeCurrent(String episodeCurrent) { this.episodeCurrent = episodeCurrent; }

    public String getQuality() { return quality; }
    public void setQuality(String quality) { this.quality = quality; }

    public String getLang() { return lang; }
    public void setLang(String lang) { this.lang = lang; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTrailerUrl() { return trailerUrl; }
    public void setTrailerUrl(String trailerUrl) { this.trailerUrl = trailerUrl; }

    public List<Category> getCategories() { return categories; }
    public void setCategories(List<Category> categories) { this.categories = categories; }

    public List<Country> getCountries() { return countries; }
    public void setCountries(List<Country> countries) { this.countries = countries; }

    public List<Episode> getEpisodes() { return episodes; }
    public void setEpisodes(List<Episode> episodes) { this.episodes = episodes; }

    public MovieTmdb getTmdb() { return tmdb; }
    public void setTmdb(MovieTmdb tmdb) { this.tmdb = tmdb; }
}
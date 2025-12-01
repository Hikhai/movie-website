package com.movieapp.model;

import java.util.ArrayList;
import java.util.List;

public class MovieDetail {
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
    private List<Category> categories = new ArrayList<>();
    private List<Country> countries = new ArrayList<>();
    private List<String> actors = new ArrayList<>();
    private List<String> directors = new ArrayList<>();
    private List<ServerEpisode> episodes = new ArrayList<>();

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }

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
    public void setLang(String lang) { this. lang = lang; }

    public String getTime() { return time; }
    public void setTime(String time) { this. time = time; }

    public String getContent() { return content; }
    public void setContent(String content) { this. content = content; }

    public String getType() { return type; }
    public void setType(String type) { this. type = type; }

    public String getTrailerUrl() { return trailerUrl; }
    public void setTrailerUrl(String trailerUrl) { this. trailerUrl = trailerUrl; }

    public List<Category> getCategories() { return categories; }
    public void setCategories(List<Category> categories) { this.categories = categories; }

    public List<Country> getCountries() { return countries; }
    public void setCountries(List<Country> countries) { this.countries = countries; }

    public List<String> getActors() { return actors; }
    public void setActors(List<String> actors) { this.actors = actors; }

    public List<String> getDirectors() { return directors; }
    public void setDirectors(List<String> directors) { this.directors = directors; }

    public List<ServerEpisode> getEpisodes() { return episodes; }
    public void setEpisodes(List<ServerEpisode> episodes) { this.episodes = episodes; }
}
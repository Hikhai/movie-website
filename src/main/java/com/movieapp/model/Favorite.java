package com.movieapp.model;

import java.sql.Timestamp;

public class Favorite {
    private int id;
    private int userId;
    private String movieSlug;
    private String movieName;
    private String moviePoster;
    private int movieYear;
    private Timestamp addedAt;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getMovieSlug() { return movieSlug; }
    public void setMovieSlug(String movieSlug) { this. movieSlug = movieSlug; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public String getMoviePoster() { return moviePoster; }
    public void setMoviePoster(String moviePoster) { this.moviePoster = moviePoster; }

    public int getMovieYear() { return movieYear; }
    public void setMovieYear(int movieYear) { this. movieYear = movieYear; }

    public Timestamp getAddedAt() { return addedAt; }
    public void setAddedAt(Timestamp addedAt) { this.addedAt = addedAt; }
}
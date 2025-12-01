package com. movieapp.model;

import java.sql.Timestamp;

public class WatchHistory {
    private int id;
    private int userId;
    private String movieSlug;
    private String movieName;
    private String moviePoster;
    private String episodeName;
    private String episodeSlug;
    private Timestamp watchedAt;

    public int getId() { return id; }
    public void setId(int id) { this. id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getMovieSlug() { return movieSlug; }
    public void setMovieSlug(String movieSlug) { this.movieSlug = movieSlug; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public String getMoviePoster() { return moviePoster; }
    public void setMoviePoster(String moviePoster) { this.moviePoster = moviePoster; }

    public String getEpisodeName() { return episodeName; }
    public void setEpisodeName(String episodeName) { this.episodeName = episodeName; }

    public String getEpisodeSlug() { return episodeSlug; }
    public void setEpisodeSlug(String episodeSlug) { this.episodeSlug = episodeSlug; }

    public Timestamp getWatchedAt() { return watchedAt; }
    public void setWatchedAt(Timestamp watchedAt) { this.watchedAt = watchedAt; }
}
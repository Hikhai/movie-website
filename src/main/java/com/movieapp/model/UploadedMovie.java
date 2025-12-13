package com.movieapp.model;

import java.sql.Timestamp;

public class UploadedMovie {
    private int id;
    private String name;
    private String description;
    private String posterUrl;
    private String videoPath;
    private int uploadedBy;
    private String uploadedByUsername;
    private int year;
    private String quality;
    private String duration;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private boolean isActive;

    // Constructor
    public UploadedMovie() {}

    public UploadedMovie(String name, String description, String posterUrl, 
                        String videoPath, int uploadedBy, int year, String quality, String duration) {
        this.name = name;
        this.description = description;
        this.posterUrl = posterUrl;
        this.videoPath = videoPath;
        this.uploadedBy = uploadedBy;
        this.year = year;
        this.quality = quality;
        this.duration = duration;
        this.isActive = true;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }

    public String getVideoPath() { return videoPath; }
    public void setVideoPath(String videoPath) { this.videoPath = videoPath; }

    public int getUploadedBy() { return uploadedBy; }
    public void setUploadedBy(int uploadedBy) { this.uploadedBy = uploadedBy; }

    public String getUploadedByUsername() { return uploadedByUsername; }
    public void setUploadedByUsername(String uploadedByUsername) { this.uploadedByUsername = uploadedByUsername; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getQuality() { return quality; }
    public void setQuality(String quality) { this.quality = quality; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
package com.movieapp.model;

public class MovieTmdb {
    private String type;
    private String id;
    private int season;
    private double voteAverage;
    private int voteCount;

    public String getType() { return type; }
    public void setType(String type) { this. type = type; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getSeason() { return season; }
    public void setSeason(int season) { this.season = season; }

    public double getVoteAverage() { return voteAverage; }
    public void setVoteAverage(double voteAverage) { this.voteAverage = voteAverage; }

    public int getVoteCount() { return voteCount; }
    public void setVoteCount(int voteCount) { this.voteCount = voteCount; }
}
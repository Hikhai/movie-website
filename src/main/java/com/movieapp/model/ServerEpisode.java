package com.movieapp.model;

import java. util.ArrayList;
import java. util.List;

public class ServerEpisode {
    private String serverName;
    private List<EpisodeItem> episodes = new ArrayList<>();

    public String getServerName() { return serverName; }
    public void setServerName(String serverName) { this.serverName = serverName; }

    public List<EpisodeItem> getEpisodes() { return episodes; }
    public void setEpisodes(List<EpisodeItem> episodes) { this.episodes = episodes; }
}
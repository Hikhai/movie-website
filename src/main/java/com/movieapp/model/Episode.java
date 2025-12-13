	package com.movieapp.model;

import java.util.List;

public class Episode {
    private String serverName;
    private List<EpisodeData> serverData;

    public String getServerName() { return serverName; }
    public void setServerName(String serverName) { this.serverName = serverName; }

    public List<EpisodeData> getServerData() { return serverData; }
    public void setServerData(List<EpisodeData> serverData) { this.serverData = serverData; }
}
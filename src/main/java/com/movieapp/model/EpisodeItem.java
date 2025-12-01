package com.movieapp.model;

public class EpisodeItem {
    private String name;
    private String slug;
    private String filename;
    private String linkEmbed;
    private String linkM3u8;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }

    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }

    public String getLinkEmbed() { return linkEmbed; }
    public void setLinkEmbed(String linkEmbed) { this.linkEmbed = linkEmbed; }

    public String getLinkM3u8() { return linkM3u8; }
    public void setLinkM3u8(String linkM3u8) { this.linkM3u8 = linkM3u8; }
}
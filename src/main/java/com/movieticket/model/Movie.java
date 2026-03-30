package com.movieticket.model;

import java.util.Date;

public class Movie {
    private String id;
    private String title;
    private String description;
    private int durationInMins;
    private String language;
    private Date releaseDate;
    
    public Movie(String id, String title, String description, int durationInMins, String language, Date releaseDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.durationInMins = durationInMins;
        this.language = language;
        this.releaseDate = releaseDate;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public int getDurationInMins() { return durationInMins; }
    public void setDurationInMins(int durationInMins) { this.durationInMins = durationInMins; }
    
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    
    public Date getReleaseDate() { return releaseDate; }
    public void setReleaseDate(Date releaseDate) { this.releaseDate = releaseDate; }
}

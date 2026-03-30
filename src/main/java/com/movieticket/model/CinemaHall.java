package com.movieticket.model;

import java.util.List;

public class CinemaHall {
    private String id;
    private String name;
    private int totalSeats;
    private List<Show> shows;
    
    public CinemaHall(String id, String name, int totalSeats, List<Show> shows) {
        this.id = id;
        this.name = name;
        this.totalSeats = totalSeats;
        this.shows = shows;
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    
    public List<Show> getShows() { return shows; }
    public void setShows(List<Show> shows) { this.shows = shows; }
}

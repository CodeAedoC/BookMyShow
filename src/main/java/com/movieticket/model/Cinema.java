package com.movieticket.model;

import java.util.List;

public class Cinema {
    private String id;
    private String name;
    private Location location;
    private List<CinemaHall> halls;
    
    public Cinema(String id, String name, Location location, List<CinemaHall> halls) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.halls = halls;
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    
    public List<CinemaHall> getHalls() { return halls; }
    public void setHalls(List<CinemaHall> halls) { this.halls = halls; }
}

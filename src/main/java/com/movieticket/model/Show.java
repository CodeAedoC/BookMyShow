package com.movieticket.model;

import java.util.Date;
import java.util.List;

public class Show {
    private String id;
    private Movie movie;
    private Date startTime;
    private Date endTime;
    private CinemaHall cinemaHall;
    private List<Seat> seats;
    
    public Show(String id, Movie movie, Date startTime, Date endTime, CinemaHall cinemaHall, List<Seat> seats) {
        this.id = id;
        this.movie = movie;
        this.startTime = startTime;
        this.endTime = endTime;
        this.cinemaHall = cinemaHall;
        this.seats = seats;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    
    public CinemaHall getCinemaHall() { return cinemaHall; }
    public void setCinemaHall(CinemaHall cinemaHall) { this.cinemaHall = cinemaHall; }
    
    public List<Seat> getSeats() { return seats; }
    public void setSeats(List<Seat> seats) { this.seats = seats; }
}

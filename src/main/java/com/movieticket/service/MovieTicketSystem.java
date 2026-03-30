package com.movieticket.service;

import com.movieticket.model.*;
import com.movieticket.enums.*;
import java.util.*;

public class MovieTicketSystem {
    private List<Cinema> cinemas;
    private List<Movie> movies;
    private Map<String, Booking> bookings;
    
    public MovieTicketSystem() {
        this.cinemas = new ArrayList<>();
        this.movies = new ArrayList<>();
        this.bookings = new HashMap<>();
    }
    
    public void addCinema(Cinema cinema) {
        this.cinemas.add(cinema);
    }
    
    public void addMovie(Movie movie) {
        this.movies.add(movie);
    }
    
    public List<Movie> getMovies() {
        return this.movies;
    }
    
    public List<Cinema> getCinemas() {
        return this.cinemas;
    }
    
    public Booking createBooking(User user, Show show, List<Seat> seats, Payment payment) {
        for (Seat seat : seats) {
            if (seat.getStatus() != SeatStatus.AVAILABLE) {
                return null;
            }
        }
        
        double totalAmount = 0;
        for (Seat seat : seats) {
            seat.setStatus(SeatStatus.RESERVED);
            totalAmount += seat.getPrice();
        }
        
        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, user, show, seats, totalAmount, BookingStatus.PENDING, new Date(), payment);
        
        if (payment.getStatus() == PaymentStatus.COMPLETED) {
            booking.setStatus(BookingStatus.CONFIRMED);
            for (Seat seat : seats) {
                seat.setStatus(SeatStatus.BOOKED);
            }
        }
        
        bookings.put(bookingId, booking);
        return booking;
    }
    
    public Booking getBooking(String bookingId) {
        return bookings.get(bookingId);
    }
    
    public void cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking != null) {
            booking.setStatus(BookingStatus.CANCELLED);
            for (Seat seat : booking.getSeats()) {
                seat.setStatus(SeatStatus.AVAILABLE);
            }
            if (booking.getPayment() != null && booking.getPayment().getStatus() == PaymentStatus.COMPLETED) {
                booking.getPayment().setStatus(PaymentStatus.REFUNDED);
            }
        }
    }
}

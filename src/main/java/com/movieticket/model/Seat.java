package com.movieticket.model;

import com.movieticket.enums.SeatStatus;
import com.movieticket.enums.SeatType;

public class Seat {
    private String id;
    private int rowNo;
    private int seatNo;
    private SeatType type;
    private SeatStatus status;
    private double price;
    
    public Seat(String id, int rowNo, int seatNo, SeatType type, SeatStatus status, double price) {
        this.id = id;
        this.rowNo = rowNo;
        this.seatNo = seatNo;
        this.type = type;
        this.status = status;
        this.price = price;
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public int getRowNo() { return rowNo; }
    public void setRowNo(int rowNo) { this.rowNo = rowNo; }
    
    public int getSeatNo() { return seatNo; }
    public void setSeatNo(int seatNo) { this.seatNo = seatNo; }
    
    public SeatType getType() { return type; }
    public void setType(SeatType type) { this.type = type; }
    
    public SeatStatus getStatus() { return status; }
    public void setStatus(SeatStatus status) { this.status = status; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

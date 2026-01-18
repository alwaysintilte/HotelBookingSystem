package com.example.HotelBookingSystem.Models;

import java.util.Date;

public class BookingDTO {
    private String id;
    private String roomNumber;
    private String roomType;
    private String name;
    private Date checkIn;
    private Date checkOut;
    private double totalPrice;

    public BookingDTO(){}

    public BookingDTO(String id, String roomNumber, String roomType, String name, Date checkIn, Date checkOut, double totalPrice) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.name = name;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
    }

    public String getId() {
        return id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getName() {
        return name;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}

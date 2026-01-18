package com.example.HotelBookingSystem.Models;

public interface IRoom {
    String getRoomNumber();
    RoomType getType();
    double getBasePrice();
    int getCapacity();
    boolean isAvailable();
    void setAvailable(boolean available);
    String getDescription();
}

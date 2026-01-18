package com.example.HotelBookingSystem.Models;

public abstract class RoomBase implements IRoom {
    protected String roomNumber;
    protected boolean isAvailable = true;
    public String getRoomNumber() {
        return roomNumber;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
    public abstract RoomType getType();
    public abstract double getBasePrice();
    public abstract int getCapacity();
    public abstract String getDescription();
}

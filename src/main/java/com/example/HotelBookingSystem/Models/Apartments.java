package com.example.HotelBookingSystem.Models;

public class Apartments extends RoomBase {
    public Apartments(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public RoomType getType() {
        return RoomType.Apartments;
    }

    @Override
    public double getBasePrice() {
        return 7000.0;
    }

    @Override
    public int getCapacity() {
        return 6;
    }

    @Override
    public String getDescription() {
        return "Апартаменты " + roomNumber + " с кухней и гостиной";
    }
}
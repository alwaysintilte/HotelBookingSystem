package com.example.HotelBookingSystem.Models;

public class DeluxeRoom extends RoomBase {
    public DeluxeRoom(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public RoomType getType() {
        return RoomType.Deluxe;
    }

    @Override
    public double getBasePrice() {
        return 5000.0;
    }

    @Override
    public int getCapacity() {
        return 3;
    }

    @Override
    public String getDescription() {
        return "Делюкс номер " + roomNumber + " с видом на море";
    }
}
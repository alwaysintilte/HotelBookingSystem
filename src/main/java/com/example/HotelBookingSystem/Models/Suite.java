package com.example.HotelBookingSystem.Models;

public class Suite extends RoomBase {
    public Suite(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public RoomType getType() {
        return RoomType.Suite;
    }

    @Override
    public double getBasePrice() {
        return 8500.0;
    }

    @Override
    public int getCapacity() {
        return 4;
    }

    @Override
    public String getDescription() {
        return "Люкс номер " + roomNumber + " с гостиной и джакузи";
    }
}
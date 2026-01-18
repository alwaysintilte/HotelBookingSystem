package com.example.HotelBookingSystem.Models;

public class StandardRoom extends RoomBase {
    public StandardRoom(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public RoomType getType() {
        return RoomType.Standard;
    }

    @Override
    public double getBasePrice() {
        return 2500.0;
    }

    @Override
    public int getCapacity() {
        return 2;
    }

    @Override
    public String getDescription() {
        return "Стандартный номер " + roomNumber;
    }
}

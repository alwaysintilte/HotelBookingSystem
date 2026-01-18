package com.example.HotelBookingSystem.Models;

public class FamilyRoom extends RoomBase {
    public FamilyRoom(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public RoomType getType() {
        return RoomType.Family;
    }

    @Override
    public double getBasePrice() {
        return 3500.0;
    }

    @Override
    public int getCapacity() {
        return 4;
    }

    @Override
    public String getDescription() {
        return "Семейный номер с двумя спальнями" + roomNumber;
    }
}

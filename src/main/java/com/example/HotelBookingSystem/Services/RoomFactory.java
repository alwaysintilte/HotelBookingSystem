package com.example.HotelBookingSystem.Services;

import com.example.HotelBookingSystem.Models.*;
import org.springframework.stereotype.Service;

@Service
public class RoomFactory {
    public RoomFactory(){}
    public IRoom createStandardRoom(String roomNumber) {
        return new StandardRoom(roomNumber);
    }
    public IRoom createDeluxeRoom(String roomNumber) {
        return new DeluxeRoom(roomNumber);
    }
    public IRoom createSuite(String roomNumber) {
        return new Suite(roomNumber);
    }
    public IRoom createFamilyRoom(String roomNumber) {
        return new FamilyRoom(roomNumber);
    }
    public IRoom createApartments(String roomNumber) {
        return new Apartments(roomNumber);
    }
    public IRoom createRoom(RoomType type, String roomNumber) {
        switch (type) {
            case Standard:
                return createStandardRoom(roomNumber);
            case Deluxe:
                return createDeluxeRoom(roomNumber);
            case Suite:
                return createSuite(roomNumber);
            case Family:
                return createFamilyRoom(roomNumber);
            case Apartments:
                return createApartments(roomNumber);
            default:
                throw new IllegalArgumentException("Неизвестный тип комнаты: " + type);
        }
    }
}
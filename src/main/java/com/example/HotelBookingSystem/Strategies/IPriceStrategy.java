package com.example.HotelBookingSystem.Strategies;

import java.util.Date;

public interface IPriceStrategy {
    double calculatePrice(double basePrice, int days, Date checkInDate);
}

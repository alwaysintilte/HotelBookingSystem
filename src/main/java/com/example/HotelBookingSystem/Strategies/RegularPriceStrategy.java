package com.example.HotelBookingSystem.Strategies;

import java.util.Date;

public class RegularPriceStrategy implements IPriceStrategy {
    public double calculatePrice(double basePrice, int days, Date checkInDate) {
        if(days>0){
            return basePrice*days;
        }
        else {
            throw new IllegalArgumentException("Количество дней должно быть положительным числом");
        }
    }
}

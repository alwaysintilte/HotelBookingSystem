package com.example.HotelBookingSystem.Strategies;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class WeekendPriceStrategy implements IPriceStrategy {
    private final double weekendCoefficient = 1.25;
    private final double regularCoefficient = 1;
    public double calculatePrice(double basePrice, int days, Date checkInDate) {
        Calendar calendar = new GregorianCalendar();
        calendar.setTime(checkInDate);
        double totalPrice = 0;
        if (days > 0) {
            for (int i = 0; i < days; i++) {
                int day = calendar.get(Calendar.DAY_OF_WEEK);
                if (day == Calendar.SATURDAY || day == Calendar.SUNDAY) {
                    totalPrice = totalPrice + basePrice * weekendCoefficient;
                }
                else {
                    totalPrice = totalPrice + basePrice * regularCoefficient;
                }
                calendar.add(Calendar.DAY_OF_MONTH, 1);
            }
            return totalPrice;
        } else {
            throw new IllegalArgumentException("Количество дней должно быть положительным числом");
        }
    }
}

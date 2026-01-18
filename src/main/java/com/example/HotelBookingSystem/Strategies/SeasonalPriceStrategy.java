package com.example.HotelBookingSystem.Strategies;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class SeasonalPriceStrategy implements IPriceStrategy {
    private final double winterCoefficient = 0.8;
    private final double springCoefficient = 1;
    private final double summerCoefficient = 1.2;
    private final double fallCoefficient = 1;
    public double calculatePrice(double basePrice, int days, Date checkInDate) {
        Calendar calendar = new GregorianCalendar();
        calendar.setTime(checkInDate);
        int month = calendar.get(Calendar.MONTH);
        if (days > 0) {
            if(month == Calendar.DECEMBER || month == Calendar.JANUARY || month == Calendar.FEBRUARY){
                return basePrice * days * winterCoefficient;
            }
            else if (month == Calendar.MARCH || month == Calendar.APRIL || month == Calendar.MAY) {
                return basePrice * days * springCoefficient;
            }
            else if (month == Calendar.JUNE || month == Calendar.JULY || month == Calendar.AUGUST) {
                return basePrice * days * summerCoefficient;
            }
            else {
                return basePrice * days * fallCoefficient;
            }
        }
        else{
            throw new IllegalArgumentException("Количество дней должно быть положительным числом");
        }
    }
}

package com.example.HotelBookingSystem.Strategies;

import java.util.Date;

public class LongStayDiscountStrategy implements IPriceStrategy {
    private final IPriceStrategy baseStrategy;
    private final double weeklyDiscount = 0.05;
    private final double monthlyDiscount = 0.15;
    private final double yearlyDiscount = 0.4;
    public LongStayDiscountStrategy(){
        this.baseStrategy = new RegularPriceStrategy();
    }
    public double calculatePrice(double basePrice, int days, Date checkInDate) {
        if(days>0){
            double total = baseStrategy.calculatePrice(basePrice, days, checkInDate);
            if (days >= 365) {
                total = total - total*yearlyDiscount;
            }else if (days >= 30) {
                total = total - total*monthlyDiscount;
            } else if (days >= 7) {
                total = total - total*weeklyDiscount;
            }
            return total;
        }
        else {
            throw new IllegalArgumentException("Количество дней должно быть положительным числом");
        }
    }
}

package com.example.HotelBookingSystem.Services;

import com.example.HotelBookingSystem.Strategies.*;
import org.springframework.stereotype.Service;

@Service
public class StrategyService {
    public IPriceStrategy getPriceStrategy(String priceStrategy) {
        switch (priceStrategy) {
            case "Regular":
                return new RegularPriceStrategy();
            case "Weekend":
                return new WeekendPriceStrategy();
            case "Seasonal":
                return new SeasonalPriceStrategy();
            case "Discount":
                return new LongStayDiscountStrategy();
            default:
                throw new IllegalArgumentException("Неизвестный тип стратегии: " + priceStrategy);
        }
    }
}

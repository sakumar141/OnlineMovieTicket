package com.booking.controller;
import java.util.List;

import org.springframework.stereotype.Service;

import com.booking.model.Booking;

@Service
public interface DiscountService  {

    public static double calculateTotal(Booking request) {
        List<Double> prices = request.getTicketPrices();
        double originalTotal = prices.stream().mapToDouble(Double::doubleValue).sum();
        double discountAmount = 0;

        // Rule 1: Check for Selected Cities (Mocked logic)
        if (!isCityEligible(request.getCity())) {
            return originalTotal;
        }

        // Rule 2: Afternoon Show (12:00 - 16:00) -> 20% Discount
        int hour = request.getShowTime().getHour();
        if (hour >= 12 && hour < 16) {
            discountAmount += originalTotal * 0.20;
        }

        // Rule 3: 50% discount on the third ticket
        if (prices.size() >= 3) {
            // Index 2 is the 3rd ticket
            discountAmount += prices.get(2) * 0.50;
        }

        return originalTotal - discountAmount;
    }

    private static boolean isCityEligible(String city) {
        List<String> eligibleCities = List.of("New York", "London", "Mumbai");
        return eligibleCities.contains(city);
    }
}
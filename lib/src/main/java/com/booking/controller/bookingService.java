package com.booking.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.booking.model.Booking;
import com.booking.repository.BookingRepository;

import jakarta.transaction.Transactional;

@Service
public class bookingService {

	@Autowired
	private BookingRepository bookingRepository;
	public Map<String, Object> cancelAndGetRefund(Long id) {
	    // 1. Fetch the booking or throw an error if ID doesn't exist
	    Booking booking = bookingRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + id));

	    // 2. CRITICAL: Check if showTime exists before doing math on it
	    if (booking.getShowTime() == null) {
	        // Option A: Assign a default time (if applicable)
	         booking.setShowTime(LocalDateTime.now()); 
	    }


	    // 3. Now it is safe to calculate the duration
	    LocalDateTime now = LocalDateTime.now();
	    long minutesUntilShow = java.time.Duration.between(now, booking.getShowTime()).toMinutes();
	    
	    double refundAmount = 0.0;
	    String message;
	    
	    // 4. Implementation of Standard Cancellation Rules
	    if (minutesUntilShow > 120) { // More than 2 hours
	        refundAmount = booking.getTotalAmount() * 0.75;
	        message = "Cancelled more than 2 hours before. 75% refund applied.";
	    } else if (minutesUntilShow >= 20) { // Between 20 mins and 2 hours
	        refundAmount = booking.getTotalAmount() * 0.50;
	        message = "Cancelled within 2 hours. 50% refund applied.";
	    } else { // Less than 20 minutes or if movie has already started
	        refundAmount = 0.0;
	        message = "Cancelled less than 20 minutes before show or show already started. No refund possible.";
	    }

	    // 5. Update status and save
	    booking.setStatus("CANCELLED");
	    bookingRepository.save(booking); 

	    // 6. Build the response
	    Map<String, Object> response = new HashMap<>();
	    response.put("message", "Booking ID " + id + " processed.");
	    response.put("policyDetail", message);
	    response.put("amountRefunded", refundAmount);
	    response.put("status", "Cancelled");
	    
	    return response;
	}


}

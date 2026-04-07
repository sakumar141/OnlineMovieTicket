package com.booking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.booking.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Custom query to find all bookings for a specific customer
    List<Booking> findByCustomerName(String customerName);

	
	List<Booking> findAllById(Booking bookingId);

	//ResponseEntity<Booking> processBooking(Booking request);

	//ResponseEntity<Booking> cancel(Long Id);
}
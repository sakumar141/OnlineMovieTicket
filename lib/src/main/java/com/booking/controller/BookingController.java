package com.booking.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.booking.model.Booking;
import com.booking.repository.BookingRepository;
import com.booking.repository.TheatreRepository;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/api/bookings") // Change this from /api/theatres
public class BookingController {

	@Autowired
	BookingRepository bookingRepository;
	@Autowired
	bookingService bookingService;

	public BookingController(BookingRepository bookingRepository) {
		// If you miss 'this.', the global variable stays null!
		bookingRepository = bookingRepository;
	}

	@PostConstruct
	public void init() {
		System.out.println("insdie post construct::" + bookingRepository.findAll());

	}

	@GetMapping
	public List<Booking> getAllBookings() {
		return bookingRepository.findAll();
	}

	@PostMapping(value = "/book", consumes = "application/json")
	public ResponseEntity<Map<String, Object>> createBooking(@RequestBody Booking request) {
		double finalPrice = DiscountService.calculateTotal(request);

		// 2. Build the response safely (check for nulls)
		Map<String, Object> response = new HashMap<>();
		response.put("movieName", request.getMovieName());
		response.put("city", request.getCity());
		response.put("showTime", request.getShowTime());
		response.put("sheetNo", request.getSheetNo());
		response.put("totalPrice", finalPrice);
		response.put("currency", "INR");

		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/cancel/{bookingId}")
	public ResponseEntity<Map<String, Object>> cancelBooking(@PathVariable("bookingId") Long id) {
		Map<String, Object> refundAmount = bookingService.cancelAndGetRefund(id);

		if (refundAmount != null) {
			return ResponseEntity
					.ok(Map.of("status", "Cancelled", "message", "Booking ID " + id + " deleted successfully.",
							"amountRefunded", refundAmount, "currency", "INR"));
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(Map.of("error", "No booking found with ID " + id));
		}
	}
}
package com.booking.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.booking.model.Booking;
import com.booking.model.Theatre;
import com.booking.repository.TheatreRepository;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/api/theatres")
public class TheatreController {
	@Autowired
	TheatreRepository theatreRepository;
	public TheatreController(TheatreRepository theatreRepository) {
        // If you miss 'this.', the global variable stays null!
        theatreRepository = theatreRepository; 
    }
	@PostConstruct
	public void init() {
	    System.out.println("insdie post construct::"+theatreRepository.findAll());
	}
    @GetMapping
    public List<Theatre> getAllTheatres() {
    	System.out.println("inside get all theatre::"+theatreRepository.findAll());
        return theatreRepository.findAll();
    }
    
    @PostMapping(value = "/calculate", consumes = "application/json")
    public ResponseEntity<Map<String, Object>> getFinalPrice(@RequestBody Booking request) {
        double finalPrice = DiscountService.calculateTotal(request);
        
        return ResponseEntity.ok(Map.of(
            "theaterId", request.getTheaterId(),
            "finalPrice", finalPrice,
            "currency", "INR"
        ));
    }
    
    
}
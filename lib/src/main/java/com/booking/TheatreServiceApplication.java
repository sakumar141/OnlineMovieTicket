package com.booking; // This is the root package

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.booking.model.Booking;
import com.booking.model.Theatre;
import com.booking.repository.BookingRepository;
import com.booking.repository.TheatreRepository;

import jakarta.transaction.Transactional;

@SpringBootApplication(scanBasePackages = "com.booking")
@EnableTransactionManagement
public class TheatreServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TheatreServiceApplication.class, args);
	}

	@Bean
	@Transactional
	CommandLineRunner initDatabase(TheatreRepository theatreRepo, BookingRepository bookingRepo) {
		return args -> {
			// Create Parent
			Theatre t1 = new Theatre();
			t1.setName("Grand Cinema");
			t1.setCity("Bengaluru");
			t1.setBase_price("500");
			
			// Create Child
			Booking b1 = new Booking();
			b1.setCustomerName("Sanjeev");
			b1.setCity("Bengaluru");
			b1.setMovieName("Interstellar");

			// Use the helper method to link them
			t1.addBooking(b1);

			// Save the Parent (CascadeType.ALL will automatically save the booking too!)
			theatreRepo.save(t1);

			System.out.println(">>> MySQL Database Initialized!");
			System.out.println(">>> Theatre Saved: " + t1.getName());
			System.out.println(">>> Booking Count: " + bookingRepo.count());
		};
	}
}

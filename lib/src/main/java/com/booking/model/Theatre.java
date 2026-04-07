package com.booking.model;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "theatres")
public class Theatre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String city;
    private String base_price;
    public void setId(Long id) {
		this.id = id;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}
	

	@OneToMany(mappedBy = "theatre", cascade = CascadeType.ALL)
	@com.fasterxml.jackson.annotation.JsonManagedReference
    private List<Booking> bookings = new ArrayList<>();

    public Theatre() {}

    // This ensures that when you add a booking to a theatre, 
    // the booking also knows which theatre it belongs to.
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.setTheatre(this);
    }

    // Standard Getters and Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getBase_price() { return base_price; }
    public void setBase_price(String base_price) { this.base_price = base_price; }
    public List<Booking> getBookings() { return bookings; }

}

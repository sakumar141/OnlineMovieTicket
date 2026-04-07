package com.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.booking.model.Theatre;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, Long> {
    // Custom query to find a theatre by name if needed
    Theatre findByName(String name);
}
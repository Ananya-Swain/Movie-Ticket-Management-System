package com.example.movieticketbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.movieticketbooking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}

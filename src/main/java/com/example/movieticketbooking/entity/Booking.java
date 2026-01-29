package com.example.movieticketbooking.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int seats;

    private double totalAmount;

    private LocalDateTime bookingTime;

    @ManyToOne
    @JoinColumn(name = "movie_show_id")
    private MovieShow movieShow;
}

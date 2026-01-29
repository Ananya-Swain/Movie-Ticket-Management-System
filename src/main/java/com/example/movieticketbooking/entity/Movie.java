package com.example.movieticketbooking.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String genre;
    private int duration;
    private double rating;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<MovieShow> shows;
}

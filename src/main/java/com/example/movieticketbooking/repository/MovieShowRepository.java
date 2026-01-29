package com.example.movieticketbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.movieticketbooking.entity.MovieShow;

public interface MovieShowRepository extends JpaRepository<MovieShow, Long> {
}

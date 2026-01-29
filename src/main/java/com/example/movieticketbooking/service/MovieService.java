package com.example.movieticketbooking.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.movieticketbooking.entity.Movie;
import com.example.movieticketbooking.repository.MovieRepository;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }
}

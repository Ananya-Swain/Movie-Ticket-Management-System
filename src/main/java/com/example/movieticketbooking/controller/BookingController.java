package com.example.movieticketbooking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.movieticketbooking.entity.MovieShow;
import com.example.movieticketbooking.repository.MovieShowRepository;
import com.example.movieticketbooking.service.BookingService;

@Controller
public class BookingController {

    private final BookingService bookingService;
    private final MovieShowRepository movieShowRepository;

    public BookingController(BookingService bookingService,
                             MovieShowRepository movieShowRepository) {
        this.bookingService = bookingService;
        this.movieShowRepository = movieShowRepository;
    }

    @PostMapping("/book")
    public String bookTicket(@RequestParam Long showId,
                             @RequestParam int seats,
                             Model model) {

        boolean isBooked = bookingService.bookTicket(showId, seats);

        if (!isBooked) {
            MovieShow show = movieShowRepository.findById(showId).orElse(null);

            model.addAttribute("movie", show.getMovie());
            model.addAttribute("error", "Not enough seats available!");

            return "movie-details";
        }

        return "booking-success";
    }
}

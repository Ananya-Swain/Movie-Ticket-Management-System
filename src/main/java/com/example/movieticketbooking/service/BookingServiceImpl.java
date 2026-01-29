package com.example.movieticketbooking.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.movieticketbooking.entity.Booking;
import com.example.movieticketbooking.entity.MovieShow;
import com.example.movieticketbooking.repository.BookingRepository;
import com.example.movieticketbooking.repository.MovieShowRepository;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final MovieShowRepository movieShowRepository;

    public BookingServiceImpl(BookingRepository bookingRepository,
                              MovieShowRepository movieShowRepository) {
        this.bookingRepository = bookingRepository;
        this.movieShowRepository = movieShowRepository;
    }

    @Override
    @Transactional
    public boolean bookTicket(Long showId, int seats) {

        MovieShow show = movieShowRepository.findById(showId).orElse(null);

        if (show == null || seats > show.getAvailableSeats()) {
            return false;
        }

        // Update available seats
        show.setAvailableSeats(show.getAvailableSeats() - seats);
        movieShowRepository.save(show);

        // Create booking
        Booking booking = new Booking();
        booking.setMovieShow(show);
        booking.setSeats(seats);
        booking.setTotalAmount(seats * show.getTicketPrice());
        booking.setBookingTime(LocalDateTime.now());

        bookingRepository.save(booking);

        return true;
    }
}

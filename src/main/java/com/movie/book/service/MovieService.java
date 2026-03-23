package com.movie.book.service;

import java.time.LocalDate;
import java.util.List;

import com.movie.book.entity.Booking;
import com.movie.book.entity.Show;

public interface MovieService {
	public List<Show> searchMovieShows(String movie, String city, LocalDate date);
    public Booking bookMovieTickets(Long showId, String user, List<String> seats);
}

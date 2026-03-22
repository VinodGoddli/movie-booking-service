package com.movie.book.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.movie.book.dto.MovieBookRequest;
import com.movie.book.entity.Booking;
import com.movie.book.entity.Show;
import com.movie.book.service.MovieService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/movie/api")
@Slf4j
public class MovieController {
	
	@Autowired
	private MovieService movieService;

    @GetMapping("/shows")
    public ResponseEntity<List<Show>> searchMovieShows(
            @RequestParam String movie,
            @RequestParam String city,
            @RequestParam String date) {
    	log.info("Search movie shows started!");
    	List<Show> shows = movieService.searchMovieShows(movie, city, LocalDate.parse(date));
    	return shows.isEmpty()
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).build()
                : ResponseEntity.status(HttpStatus.OK).build();     
    }

    @PostMapping("/book")
    public ResponseEntity<Booking> bookTickets(@RequestBody MovieBookRequest request) {
    	log.info("Booking movie tickets started!");
    	Booking booking =movieService.bookMovieTickets(request.getShowId(), request.getUserName(), request.getSeats());
    	return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }

}

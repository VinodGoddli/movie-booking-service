package com.movie.book.data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.movie.book.entity.Movie;
import com.movie.book.entity.Seat;
import com.movie.book.entity.Show;
import com.movie.book.entity.Theatre;
import com.movie.book.repository.SeatRepository;
import com.movie.book.repository.ShowRepository;

@Component
public class MovieDataLoader implements CommandLineRunner {

	@Autowired
	private ShowRepository showRepository;
	@Autowired
	private SeatRepository seatRepository;

	@Override
	public void run(String... args) {

		List<Movie> movies = Arrays.asList(
				new Movie("Bahubali"),
				new Movie("Avatar"),
				new Movie("KGF"));

		List<Theatre> theatres = Arrays.asList(
				new Theatre("PVR-Elements Mall", "Bangalore"),
				new Theatre("INOX-Orion Mall", "Mumbai"));

		List<LocalTime> showTimes = Arrays.asList(
				LocalTime.of(10, 30), LocalTime.of(14, 0), LocalTime.of(18, 30));

		List<Show> shows = movies.stream()
				.flatMap(movie -> theatres.stream()
						.flatMap(theatre -> showTimes.stream()
								.map(time -> {
										Show show = new Show();
										show.setMovie(movie);
										show.setTheatre(theatre);
										show.setShowDate(LocalDate.now());
										show.setShowTime(time);
										return show;
				}))).collect(Collectors.toList());

		showRepository.saveAll(shows);

		shows.forEach(this::createSeatsForShow);

	}

	private void createSeatsForShow(Show show) {

		List<String> rows = Arrays.asList("A", "B", "C");

		List<Seat> seats = rows.stream().flatMap(row -> IntStream.rangeClosed(1, 4).mapToObj(i -> {
			Seat seat = new Seat();
			seat.setSeatNumber(row + i);
			seat.setBooked(false);
			seat.setShow(show);
			return seat;
		})).collect(Collectors.toList());

		seatRepository.saveAll(seats);
	}

}

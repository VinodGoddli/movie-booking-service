package com.movie.book.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.movie.book.entity.Booking;
import com.movie.book.entity.Seat;
import com.movie.book.entity.Show;
import com.movie.book.exception.SeatAlreadyBookedException;
import com.movie.book.repository.BookingRepository;
import com.movie.book.repository.SeatRepository;
import com.movie.book.repository.ShowRepository;

//import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class MovieService {
	
	@Autowired
	private ShowRepository showRepository;
	@Autowired
    private SeatRepository seatRepository;
	@Autowired
    private BookingRepository bookingRepository;

    /*
     * Getting movie shows
     */
    public List<Show> searchMovieShows(String movie, String city, LocalDate date) {
    	List<Show> showList= showRepository.findByMovieNameAndTheatreCityAndShowDate(movie, city, date);
    	log.info("Show count for selected {}, {} , {}: {}",movie, city, date, showList.size());
    	return showList;
    }
    
    /*
     * Booking movie
     */
    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.SERIALIZABLE)
    public Booking bookMovieTickets(Long showId, String user, List<String> seats) {
    	log.info("Movie booking started");
    	long startTime = System.currentTimeMillis();
    	
    	//use Redis cache to lock the seats based on user, showid and seats
    	
        List<Seat> seatList = seatRepository.findByShowIdAndSeatNumberIn(showId, seats);
       
		for (Seat seat : seatList) {
			if (seat.isBooked()) {
				log.warn("Selected seat {} already booked",seat.getSeatNumber());
				throw new SeatAlreadyBookedException("Selected Seat '"+seat.getSeatNumber()+"' already booked");
			}
			
			seat.setBooked(true); //add the locked seats to booking
		}

        Booking booking = new Booking();
        booking.setUserName(user);
        booking.setSeats(seats);
        booking.setShow(seatList.get(0).getShow());
       
        Booking bookingResponse = bookingRepository.save(booking);
        //release the locked seats in Redis cache to allow another user to book it
        long duration = startTime-System.currentTimeMillis();
        log.info("Movie booking ended and took {} milliseconds to book it",duration);
        return bookingResponse;
    }
}

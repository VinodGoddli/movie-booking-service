package com.movie.book.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.movie.book.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
	
	public List<Booking> findByUserName(String userName);

}
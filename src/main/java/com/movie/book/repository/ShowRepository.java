package com.movie.book.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.movie.book.entity.Show;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByMovieNameAndTheatreCityAndShowDate(String movieName, String city, LocalDate date);
}

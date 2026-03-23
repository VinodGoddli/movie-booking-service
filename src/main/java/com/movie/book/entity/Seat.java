package com.movie.book.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Seat {
	@Id
	@GeneratedValue
    private Long id;
    private String seatNumber;
    private boolean booked;

    @ManyToOne(fetch = FetchType.EAGER)
    private Show show;
}

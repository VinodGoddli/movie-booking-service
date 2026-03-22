package com.movie.book.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Seat {
	@Id
	@GeneratedValue
    private Long seatID;
    private String seatNumber;
    private boolean booked;

    @ManyToOne
    private Show show;
}

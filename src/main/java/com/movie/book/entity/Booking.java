package com.movie.book.entity;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Booking {
	@Id
	@GeneratedValue
    private Long bookingId;

    @ManyToOne
    private Show show;

    private String userName;

    @ElementCollection
    private List<String> seats;
}

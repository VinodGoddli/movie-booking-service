package com.movie.book.entity;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import lombok.Data;

@Entity
@Data
public class Booking {
	@Id
	@GeneratedValue
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    private Show show;

    private String userName;

    @ElementCollection
    @CollectionTable(
        name = "booking_seats",
        joinColumns = @JoinColumn(name = "booking_id")
    )
    @Column(name = "seats")
    private List<String> seats;
}

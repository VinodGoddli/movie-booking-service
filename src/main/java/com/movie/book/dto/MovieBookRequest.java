package com.movie.book.dto;

import java.util.List;

import lombok.Data;

@Data
public class MovieBookRequest {
	private Long showId;
    private String userName;
    private List<String> seats;
}

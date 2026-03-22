package com.movie.book.exception;

public class SeatAlreadyBookedException extends RuntimeException{
	public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

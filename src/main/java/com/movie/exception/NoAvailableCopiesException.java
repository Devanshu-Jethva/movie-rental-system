package com.movie.exception;

import org.springframework.http.HttpStatus;

public class NoAvailableCopiesException extends BaseException {

	private static final long serialVersionUID = -1806965464088231846L;

	public NoAvailableCopiesException(String message) {
		super(HttpStatus.BAD_REQUEST, message);
	}

}
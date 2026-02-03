package com.movie.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends BaseException {

	private static final long serialVersionUID = -7392080464525185189L;
	private static final HttpStatus status = HttpStatus.NOT_FOUND;

	/**
	 * @param status
	 * @param message
	 * @param cause
	 */
	public NotFoundException(final String message, final Throwable cause) {
		super(status, message, cause);
	}

	/**
	 * @param status
	 * @param message
	 */
	public NotFoundException(final String message) {
		super(status, message);
	}

	/**
	 * @param status
	 * @param cause
	 */
	public NotFoundException(final Throwable cause) {
		super(status, cause);
	}

}

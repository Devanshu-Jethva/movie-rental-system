package com.movie.dto;

import java.io.Serializable;
import java.time.LocalDate;

import lombok.Data;

@Data
public class RentalDTO implements Serializable {

	private static final long serialVersionUID = 9123334376071606372L;

	private Long id;

	private MovieDTO movieDTO;

	private String rentedBy;

	private LocalDate rentalDate;

	private LocalDate returnDate;

	private Boolean returned;
}

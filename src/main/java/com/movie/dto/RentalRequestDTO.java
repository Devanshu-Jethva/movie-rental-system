package com.movie.dto;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RentalRequestDTO implements Serializable {

	private static final long serialVersionUID = 5642665648017901035L;

	@NotNull(message = "Movie id is required")
	private Long movieId;

	@NotBlank(message = "Rented By name is required")
	private String rentedBy;

}

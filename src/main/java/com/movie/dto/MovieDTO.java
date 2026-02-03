package com.movie.dto;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MovieDTO implements Serializable {

	private static final long serialVersionUID = 3486724199206600926L;

	private Long id;

	@NotNull(message = "Title is required")
	private String title;

	@NotBlank(message = "Genre is required")
	private String genre;

	@NotBlank(message = "Director is required")
	@Size(min = 1, max = 5000)
	private String director;

	@NotNull(message = "Release Date is required")
	private LocalDate releaseDate;

	@NotNull(message = "Total Copies is required")
	@Positive(message = "Must be positive")
	private Integer totalCopies;

	private Integer availableCopies;

	@NotBlank(message = "Description is required")
	private String description;

}
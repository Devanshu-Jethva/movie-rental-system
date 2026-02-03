package com.movie.entity;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@Table(name = "movie")
@EqualsAndHashCode(callSuper = false)
public class Movie implements Serializable {

	private static final long serialVersionUID = 2053261133486306668L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String title;

	@Column(nullable = false)
	private String genre;

	@Column(nullable = false)
	private String director;

	@Column(name = "release_date")
	private LocalDate releaseDate;

	@Column(nullable = false)
	private Integer totalCopies;

	@Column(nullable = false)
	private Integer availableCopies;

	@Column(length = 1000)
	private String description;
}

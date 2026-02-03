package com.movie.entity;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@Table(name = "rental")
@EqualsAndHashCode(callSuper = false)
public class Rental implements Serializable {

	private static final long serialVersionUID = 6601691047084931653L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "movie_id", nullable = false)
	private Movie movie;

	@Column(name = "rented_by", nullable = false)
	private String rentedBy;

	@Column(name = "rental_date", nullable = false)
	private LocalDate rentalDate;

	@Column(name = "return_date")
	private LocalDate returnDate;

	@Column(nullable = false)
	private Boolean returned = Boolean.FALSE;
}

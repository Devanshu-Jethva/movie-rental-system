package com.movie.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.movie.entity.Movie;
import com.movie.entity.Rental;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {

	// Find all rentals that are not returned
	List<Rental> findByReturned(Boolean returned);

	// Find rentals by customer name
	List<Rental> findByRentedBy(String rentedBy);

	void deleteByMovie(Movie movie);
}

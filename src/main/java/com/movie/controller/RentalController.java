package com.movie.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movie.dto.GenericResponseHandlers;
import com.movie.dto.RentalDTO;
import com.movie.dto.RentalRequestDTO;
import com.movie.exception.NoAvailableCopiesException;
import com.movie.exception.NotFoundException;
import com.movie.exception.ValidationException;
import com.movie.service.RentalService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/rental")
public class RentalController {

	private final RentalService rentalService;

	/**
	 * create rental
	 * 
	 * @param rentalRequest
	 * @return
	 * @throws NoAvailableCopiesException
	 * @throws NotFoundException
	 */
	@PostMapping
	public ResponseEntity<Object> createRental(@RequestBody RentalRequestDTO rentalRequest)
			throws NotFoundException, NoAvailableCopiesException {
		RentalDTO createdRental = rentalService.createRental(rentalRequest);
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.CREATED)
				.setMessage("Rental Created Successfully").setData(createdRental).create();
	}

	/**
	 * Get all rentals
	 * 
	 * @return
	 */
	@GetMapping
	public ResponseEntity<Object> getAllRentals() {
		List<RentalDTO> rentals = rentalService.getAllRentals();
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setMessage("Rentals fetched successfully")
				.setData(rentals).create();
	}

	/**
	 * return rented movie
	 * 
	 * @param id
	 * @return
	 * @throws ValidationException
	 * @throws NotFoundException
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Object> returnRental(@PathVariable Long id) throws NotFoundException, ValidationException {
		rentalService.returnRental(id);
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setMessage("Movie returned successfully")
				.create();
	}
}
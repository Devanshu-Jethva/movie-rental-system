package com.movie.service;

import java.util.List;

import com.movie.dto.RentalDTO;
import com.movie.dto.RentalRequestDTO;
import com.movie.exception.NoAvailableCopiesException;
import com.movie.exception.NotFoundException;
import com.movie.exception.ValidationException;

public interface RentalService {

	/**
	 * 
	 * @param rentalRequest
	 * @return
	 * @throws NotFoundException
	 * @throws NoAvailableCopiesException
	 */
	RentalDTO createRental(RentalRequestDTO rentalRequest) throws NotFoundException, NoAvailableCopiesException;

	/**
	 * 
	 * @return
	 */
	List<RentalDTO> getAllRentals();

	/**
	 * 
	 * @param id
	 * @throws NotFoundException
	 * @throws ValidationException
	 */
	void returnRental(Long id) throws NotFoundException, ValidationException;

}

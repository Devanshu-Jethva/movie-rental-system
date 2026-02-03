package com.movie.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.movie.dto.RentalDTO;
import com.movie.dto.RentalRequestDTO;
import com.movie.entity.Movie;
import com.movie.entity.Rental;
import com.movie.exception.NoAvailableCopiesException;
import com.movie.exception.NotFoundException;
import com.movie.exception.ValidationException;
import com.movie.mapper.RentalMapper;
import com.movie.repository.MovieRepository;
import com.movie.repository.RentalRepository;
import com.movie.service.RentalService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Throwable.class)
public class RentalServiceImpl implements RentalService {

	private final RentalRepository rentalRepository;
	private final MovieRepository movieRepository;
	private final RentalMapper rentalMapper;

	@Override
	public RentalDTO createRental(RentalRequestDTO rentalRequest) throws NotFoundException, NoAvailableCopiesException {
		Movie movie = movieRepository.findById(rentalRequest.getMovieId())
				.orElseThrow(() -> new NotFoundException("Movie Not Found for id " + rentalRequest.getMovieId()));

		if (movie.getAvailableCopies() <= 0) {
			throw new NoAvailableCopiesException("No available copies for movie ");
		}

		movie.setAvailableCopies(movie.getAvailableCopies() - 1);
		movieRepository.save(movie);

		Rental rental = rentalMapper.toEntity(rentalRequest);
		rental.setMovie(movie);

		return rentalMapper.toDto(rentalRepository.save(rental));
	}

	@Override
	public List<RentalDTO> getAllRentals() {
		return rentalMapper.toDtos(rentalRepository.findAll());
	}

	@Override
	public void returnRental(Long id) throws NotFoundException, ValidationException {
		Rental rental = rentalRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Rental Not Found for id " + id));

		if (rental.getReturned()) {
			throw new ValidationException("Rental with id " + id + " has already been returned");
		}

		rental.setReturned(true);
		rental.setReturnDate(LocalDate.now());
		rentalRepository.save(rental);

		Movie movie = rental.getMovie();
		movie.setAvailableCopies(movie.getAvailableCopies() + 1);
		movieRepository.save(movie);
	}
}
package com.movie.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.movie.dto.MovieDTO;
import com.movie.entity.Movie;
import com.movie.exception.NotFoundException;
import com.movie.exception.ValidationException;
import com.movie.mapper.MovieMapper;
import com.movie.repository.MovieRepository;
import com.movie.repository.RentalRepository;
import com.movie.service.MovieService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Throwable.class)
public class MovieServiceImpl implements MovieService {

	private final MovieRepository movieRepository;

	private final MovieMapper movieMapper;

	private final RentalRepository rentalRepository;

	@Override
	public MovieDTO createMovie(MovieDTO movieDTO) {
		Movie movie = movieMapper.toEntity(movieDTO);
		return movieMapper.toDto(movieRepository.save(movie));
	}

	@Override
	public List<MovieDTO> getAllMovies() {
		return movieMapper.toDtos(movieRepository.findAll());
	}

	@Override
	public MovieDTO getMovieById(Long id) throws NotFoundException {
		Movie movie = movieRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Movie Not Found for id " + id));
		return movieMapper.toDto(movie);
	}

	@Override
	public MovieDTO updateMovie(Long id, MovieDTO movieDTO) throws NotFoundException, ValidationException {
		Movie movie = movieRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Movie Not Found for id " + id));

		movie.setTitle(movieDTO.getTitle());
		movie.setGenre(movieDTO.getGenre());
		movie.setDirector(movieDTO.getDirector());
		movie.setReleaseDate(movieDTO.getReleaseDate());
		movie.setDescription(movieDTO.getDescription());

		if (movie.getTotalCopies() != movieDTO.getTotalCopies()) {
			int rentedCopies = movie.getTotalCopies() - movie.getAvailableCopies();

			// Better error message
			if (rentedCopies > movieDTO.getTotalCopies()) {
				throw new ValidationException(String.format(
						"Cannot reduce total copies to %d. Currently %d copies are rented. "
								+ "Total copies must be at least %d",
						movieDTO.getTotalCopies(), rentedCopies, rentedCopies));
			}

			int difference = movieDTO.getTotalCopies() - movie.getTotalCopies();
			movie.setTotalCopies(movieDTO.getTotalCopies());
			movie.setAvailableCopies(movie.getAvailableCopies() + difference);
		}

		return movieMapper.toDto(movieRepository.save(movie));
	}

	@Override
	public void deleteMovie(Long id) throws NotFoundException {
		Movie movie = movieRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Movie Not Found for id " + id));
		rentalRepository.deleteByMovie(movie);
		movieRepository.delete(movie);
	}

}

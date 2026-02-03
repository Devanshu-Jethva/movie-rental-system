package com.movie.service;

import java.util.List;

import com.movie.dto.MovieDTO;
import com.movie.exception.NotFoundException;
import com.movie.exception.ValidationException;

public interface MovieService {

	/**
	 * 
	 * @param movie
	 * @return
	 */
	MovieDTO createMovie(MovieDTO movieDTO);

	/**
	 * 
	 * @return
	 */
	List<MovieDTO> getAllMovies();

	/**
	 * 
	 * @param id
	 * @return
	 * @throws NotFoundException
	 */
	MovieDTO getMovieById(Long id) throws NotFoundException;

	/**
	 * 
	 * @param id
	 * @param movieDTO
	 * @return
	 * @throws NotFoundException
	 * @throws ValidationException
	 */
	MovieDTO updateMovie(Long id, MovieDTO movieDTO) throws NotFoundException, ValidationException;

	/**
	 * 
	 * @param id
	 * @throws NotFoundException
	 */
	void deleteMovie(Long id) throws NotFoundException;
}

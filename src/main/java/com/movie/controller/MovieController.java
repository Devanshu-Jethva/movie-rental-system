package com.movie.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movie.dto.GenericResponseHandlers;
import com.movie.dto.MovieDTO;
import com.movie.exception.NotFoundException;
import com.movie.exception.ValidationException;
import com.movie.service.MovieService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/movie")
@RequiredArgsConstructor
@Slf4j
public class MovieController {

	private final MovieService movieService;

	/**
	 * add Movie
	 * 
	 * @param MovieDTO
	 * @return
	 */
	@PostMapping
	public ResponseEntity<Object> addMovie(@RequestBody @Valid final MovieDTO MovieDTO) {
		log.info("Inside add Movie method {}", MovieDTO);
		MovieDTO movie = movieService.createMovie(MovieDTO);
		log.info("Outside add Movie method ");
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.CREATED)
				.setMessage("Movie Created Successfully").setData(movie).create();
	}

	/**
	 * get Movie by id
	 * 
	 * @param id
	 * @return
	 * @throws NotFoundException
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Object> getMovie(@PathVariable final Long id) throws NotFoundException {
		log.info("Inside get Movie ");
		MovieDTO MovieDTO = movieService.getMovieById(id);
		log.info("Outside get Movie ");
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage("Movie detail displayed successfully").setData(MovieDTO).create();
	}

	/**
	 * Update Movie by id
	 * 
	 * @param id
	 * @param MovieDTO
	 * @return
	 * @throws ValidationException
	 * @throws NotFoundException
	 */
	@PutMapping("/{id}")
	public ResponseEntity<Object> updateMovie(@PathVariable final Long id, @RequestBody @Valid final MovieDTO MovieDTO)
			throws ValidationException, NotFoundException {
		log.info("Inside update Movie {}", MovieDTO);
		MovieDTO updateMovie = movieService.updateMovie(id, MovieDTO);
		log.info("Outside update Movie");
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(updateMovie)
				.setMessage("Movie updated successfully").create();
	}

	/**
	 * Get Movie List
	 * 
	 * @return
	 */
	@GetMapping
	public ResponseEntity<Object> getMovieList() {
		log.info("Inside get Movie list");
		List<MovieDTO> movies = movieService.getAllMovies();
		log.info("Outside get Movie list method");
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setMessage("Movies fetched successfully")
				.setData(movies).create();
	}

	/**
	 * delete movie by id
	 * 
	 * @param id
	 * @return
	 * @throws NotFoundException
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Object> deleteMovie(@PathVariable Long id) throws NotFoundException {
		log.info("Inside delete Movie ");
		movieService.deleteMovie(id);
		log.info("Outside delete Movie ");
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setMessage("Movies deleted successfully")
				.create();
	}
}

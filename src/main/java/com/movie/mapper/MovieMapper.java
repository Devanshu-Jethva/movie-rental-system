package com.movie.mapper;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.movie.dto.MovieDTO;
import com.movie.entity.Movie;

@Component
public class MovieMapper {

	public Movie toEntity(MovieDTO movieDTO) {
		Movie movie = new Movie();
		BeanUtils.copyProperties(movieDTO, movie);
		movie.setAvailableCopies(movie.getTotalCopies());
		return movie;
	}

	public MovieDTO toDto(Movie movie) {
		MovieDTO movieDTO = new MovieDTO();
		BeanUtils.copyProperties(movie, movieDTO);
		return movieDTO;
	}

	public List<MovieDTO> toDtos(List<Movie> movies) {
		return movies.stream().map(this::toDto).toList();
	}

}

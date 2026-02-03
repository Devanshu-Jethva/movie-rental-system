package com.movie.mapper;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.movie.dto.RentalDTO;
import com.movie.dto.RentalRequestDTO;
import com.movie.entity.Rental;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class RentalMapper {

	private final MovieMapper movieMapper;

	public RentalDTO toDto(Rental rental) {
		RentalDTO rentalDTO = new RentalDTO();
		BeanUtils.copyProperties(rental, rentalDTO);
		rentalDTO.setMovieDTO(movieMapper.toDto(rental.getMovie()));
		return rentalDTO;
	}

	public Rental toEntity(RentalRequestDTO rentalRequest) {
		Rental rental = new Rental();
		BeanUtils.copyProperties(rentalRequest, rental);
		rental.setRentalDate(LocalDate.now());
		return rental;
	}

	public List<RentalDTO> toDtos(List<Rental> rentals) {
		return rentals.stream().map(this::toDto).toList();
	}

}

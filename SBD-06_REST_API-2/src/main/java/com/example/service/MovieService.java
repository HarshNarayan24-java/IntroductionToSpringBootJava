package com.example.service;

import org.springframework.stereotype.Service;

import com.example.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MovieService {

	public Movie getMovieById(int id) {

		Movie movie = new Movie();
		movie.setId(101);
		movie.setMovieName("Tarzan");
		movie.setPrice(1500.90);

		if (movie == null) {
			
			log.warn("Movie not Found");
}

		return movie;

	}

}

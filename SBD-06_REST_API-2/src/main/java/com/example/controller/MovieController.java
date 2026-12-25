package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Movie;
import com.example.service.MovieService;

@RestController
public class MovieController {

	@Autowired
	public MovieService movieService;

	@Value("${movie.name}")
	private String movieName;

	@GetMapping("/")
	public void test() {

		System.out.println("MOVIE :" + movieName);
	}

	// ADD MOVIE ------post
	@PostMapping("/addMovie")
	public ResponseEntity<Movie> addMovie(@RequestBody Movie movie) {

		System.out.println("Movie from UI:" + movie);

		return new ResponseEntity<Movie>(movie, HttpStatus.CREATED);
	}

	// Get Movie by ID---- 1.RequestParam, 2.Path Variable------GET
	@GetMapping("/getMovie/{id}")
	public ResponseEntity<?> getrMovieById(@PathVariable("id") int id) {

		Movie movie = movieService.getMovieById(id);

		if (movie == null) {
			return new ResponseEntity("Movie not Found", HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity(movie, HttpStatus.OK);
	}

}

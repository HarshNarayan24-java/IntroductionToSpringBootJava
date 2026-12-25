package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Movie;

@RestController
public class MovieController {

	// ADD MOVIE ------post
	@PostMapping("/addMovie")
	public void addMovie(@RequestBody Movie movie) {

		System.out.println("Movie from UI:" + movie);
	}

	// Get Movie by ID---- 1.RequestParam, 2.Path Variable------GET
	@GetMapping("/getMovie/{id}")
	public void getrMovieById(@PathVariable("id") int id) {

		System.out.println("MOVIE:" + id);
	}

}

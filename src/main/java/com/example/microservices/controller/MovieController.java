package com.example.microservices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.example.microservices.entity.Movie;
import com.example.microservices.service.MovieService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/movies")
@Slf4j
public class MovieController {
	
	@Autowired
	private MovieService movieService;
	
	@GetMapping("/{id}")
	public ResponseEntity<Movie> getMovie(@PathVariable Long id){
		Movie movie = movieService.read(id);
		log.info("Read Movie with id: {}",id);
		return ResponseEntity.ok(movie);
			
	}
	@GetMapping("/all")
	public ResponseEntity<List<Movie>> getAll(){
		List<Movie> readall = movieService.readall();
		log.info("Readall movies: {}");
		return new ResponseEntity<List<Movie>>(readall, HttpStatus.OK);
}
	@PostMapping("/save")
	public ResponseEntity<Movie> save(@RequestBody Movie movie){
		Movie createMovie = movieService.create(movie);
		log.info("Create Movie With id: {}",createMovie.getId());
		return new ResponseEntity<>(createMovie,HttpStatus.OK);
	}
	@PutMapping("/{id}")
	public Movie update(@PathVariable Long id,@RequestBody Movie movie){
		movie.setId(id);
		return movieService.update(id, movie);
		
	}
	@DeleteMapping("/{id}")
	public void deleteMovie(@PathVariable Long id) {
		log.info("Deleted movie with id: {}",id);
		movieService.delete(id);
		
	}
}


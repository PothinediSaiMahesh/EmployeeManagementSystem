package com.example.microservices.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.microservices.entity.Movie;
import com.example.microservices.exception.InvalidDataException;
import com.example.microservices.exception.NotFoundException;
import com.example.microservices.repo.MovieRepository;

@Service
@Transactional
public class MovieService {
	
	@Autowired
	private MovieRepository repo;
	
	//CRUD Operations
	
	//1)Create
	
	public Movie create(Movie movie) {
		if(movie == null) {
			throw new InvalidDataException("Invalid Movie");
			
		}
		return repo.save(movie);
		
		
	}
	//2)fetch
	
	public Movie read(Long id) {
		return repo.findById(id).orElseThrow(() -> new NotFoundException("Movie not found"+id));
		
	}
	
	//3)fetch all
	
	public List<Movie> readall(){
		return repo.findAll();
	}
	
	//4)update
	public Movie update(Long id,Movie update) {
		
		if(id==null|| update ==null) {
			throw new InvalidDataException("Invalid Movie");
		}
		 Movie movie = repo.findById(id).orElseThrow(() -> new NotFoundException("Movie not found with id  "+id));
		
		 movie.setId(update.getId());
		 movie.setName(update.getName());
		 movie.setActors(update.getActors());
		 movie.setDirectors(update.getDirectors());
		 
		 return repo.save(movie);
	}
	//5)Delete
	public void delete(Long id) {
		if(repo.existsById(id)) {
			repo.deleteById(id);
		}else 
			throw new NotFoundException("Movie not found with id");
	}
	
	
	
	
	

}

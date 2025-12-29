package com.example.microservices.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.microservices.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

}

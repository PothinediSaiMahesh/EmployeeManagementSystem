package com.example.microservices.exception;

public class InvalidDataException extends RuntimeException{
	
	public InvalidDataException(String message) {
		super(message);
	}

}

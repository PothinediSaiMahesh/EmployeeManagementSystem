package com.example.microservices.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.example.microservices.exception.InvalidDataException;
import com.example.microservices.exception.NotFoundException;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
	
	@Getter
	static class Error{
		
		private final String reason;
		
		private final String message;
		
		Error(String reason,String message){
			this.reason = reason;
			this.message= message;
		}
		
	}
	
	@ExceptionHandler({InvalidDataException.class,HttpMessageNotReadableException.class})
	@ResponseBody
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Error handleInvalidDataException(Throwable t) {

	    log.warn(t.getMessage());

	    return new Error(
	            HttpStatus.BAD_REQUEST.getReasonPhrase(),
	            t.getMessage()
	    );
	}

	//404 Not Found Exception Handle
	@ExceptionHandler(NotFoundException.class)
	@ResponseBody
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Error handleNotFoundException(NotFoundException nf) {
		log.warn(nf.getMessage());
		return new Error(HttpStatus.NOT_FOUND.getReasonPhrase(),nf.getMessage());
		
	}
	//Handle Unknown Errors
	@ExceptionHandler(Exception.class)
	@ResponseBody
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Error handleUnknowmException(Exception ex) {
		log.warn(ex.getMessage());
		return new Error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),ex.getMessage());
		
	}
	
	

}

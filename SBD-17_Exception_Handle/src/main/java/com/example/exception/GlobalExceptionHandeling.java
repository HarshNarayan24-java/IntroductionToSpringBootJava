package com.example.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.dto.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandeling {

	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<?> nullPointereExceptionHnadeling(NullPointerException ex) {

		return new ResponseEntity("Null Value Found", HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(EmployeeNotFound.class)
	public ResponseEntity<?> employeeNotFoundHandler(EmployeeNotFound ex) {

		APIResponse response = new APIResponse();
		response.setErrorMessage(ex.getMessage());
		response.setErrorCode(HttpStatus.NOT_FOUND.value());
		response.setTimeStamp(LocalDateTime.now());

		return new ResponseEntity(response, HttpStatus.NOT_FOUND);
	}
}

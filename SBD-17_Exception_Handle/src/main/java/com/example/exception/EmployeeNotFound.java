package com.example.exception;

public class EmployeeNotFound extends RuntimeException{

	public EmployeeNotFound(String msg) {
		
		super(msg);
	}
	
}

package com.example.controller;

import javax.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.EmployeeRequestDTO;

@RestController
public class EmployeeController {

	
	@PostMapping("/")
	public String addEmployee(@Valid @RequestBody EmployeeRequestDTO employee) {
		
		//@Valid ------ before @RequestBody because we need valid input not null input
		
		return "Employee Added";
	}
	
}

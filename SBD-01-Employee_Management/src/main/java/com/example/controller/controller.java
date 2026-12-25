package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.entity.Employee;
import com.example.service.EmployeeService;

@Controller
public class controller {

	@Autowired
	public EmployeeService employeeService;

	@GetMapping("/")
	public String homepPage() {

		return "index";
	}

	@GetMapping("/reg")
	public String register(@ModelAttribute Employee employee) {

		System.out.println("Registration Called.." + employee);

		employeeService.addEmployee(employee);

		return "success";

	}
}

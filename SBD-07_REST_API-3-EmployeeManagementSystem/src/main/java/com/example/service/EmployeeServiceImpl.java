package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Employee;
import com.example.repo.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	public EmployeeRepo empRepo;
	
	@Override
	public String addEmployee(Employee employee) {
		
		Employee emp = empRepo.save(employee);
		
		return "Employee Saved : " + emp.getName();
	}

}

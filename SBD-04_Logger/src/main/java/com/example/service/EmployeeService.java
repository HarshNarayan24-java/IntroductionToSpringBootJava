package com.example.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class EmployeeService {
	
	
	 Logger log = LoggerFactory.getLogger(EmployeeService.class);

	
	public void login(String uname, String pass) {
		
		log.info("Login Employee");
	}

}

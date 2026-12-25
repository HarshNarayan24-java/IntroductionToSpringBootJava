package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.service.EmployeeService;

@SpringBootApplication
public class Sbd4LoggerApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(Sbd4LoggerApplication.class, args);
		
		EmployeeService es = ctx.getBean(EmployeeService.class);
		
		es.login("Harsh", "223");
		
	}

}

package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.entity.Employee;

@SpringBootApplication
public class Sbd2LombokApplication {

	public static void main(String[] args) {
		SpringApplication.run(Sbd2LombokApplication.class, args);

		Employee emp = new Employee();
		emp.setId(11);
		emp.setName("Harsh");
		emp.setIsactive(true);

		System.out.println(emp.getId() + " " + emp.getName());
		System.out.println(emp);


		Employee emp1 = new Employee();
		emp1.setId(11);
		emp1.setName("Harsh");
		emp1.setIsactive(true);

		System.out.println(emp.equals(emp1));
	}
}

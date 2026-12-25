package com.example.entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;

import com.example.utils.EmployeeStatus;

import lombok.Data;
import lombok.NoArgsConstructor;

///////////---------SBD-8 ----- we will move multiple/list of employees to the DB...

@Entity
@Data
@NoArgsConstructor
@Table(name = "Employee_Data")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String name;

	private String username;

	private String email;

	private double salery;

	private String address;

	private String password;

	private EmployeeStatus status;

	/// ---------------------------DTO-------------------
	@CreationTimestamp
	private LocalDate registerDate;
}

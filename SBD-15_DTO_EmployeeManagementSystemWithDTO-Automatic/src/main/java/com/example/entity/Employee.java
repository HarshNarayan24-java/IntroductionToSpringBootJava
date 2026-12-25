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
@Table(name = "Employee_System")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "Employee_Name", nullable = true, length = 100)
	private String name;

	@Column(name = "Employee_Username", nullable = true, length = 100)
	private String username;

	@Column(name = "Employee_eMail", nullable = true, length = 100)
	private String email;

	@Column(name = "Employee_Salery", nullable = true, length = 100)
	private double salery;

	@Column(name = "Employee_Address", nullable = true, length = 100)
	private String address;

	@Column(name = "Employee_Password", nullable = true, length = 100)
	private String password;
	
	@Column(name = "Employee_Status", nullable = true, length = 100)
	private EmployeeStatus status;

	///---------------------------DTO-------------------
	@CreationTimestamp
	@Column(name = "Registeration_Date", nullable = true, length = 100)
	private LocalDate registerDate;
}

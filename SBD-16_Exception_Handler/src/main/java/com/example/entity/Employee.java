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

	@Column(name = "Employee_Name")
	private String name;

	@Column(name = "Employee_Username")
	private String username;

	@Column(name = "Employee_eMail")
	private String email;

	@Column(name = "Employee_Salery")
	private double salery;

	@Column(name = "Employee_Address")
	private String address;

	@Column(name = "Employee_Password")
	private String password;
	
	@Column(name = "Employee_Status")
	private EmployeeStatus status;

	///---------------------------DTO-------------------
	@CreationTimestamp
	private LocalDate registerDate;
}

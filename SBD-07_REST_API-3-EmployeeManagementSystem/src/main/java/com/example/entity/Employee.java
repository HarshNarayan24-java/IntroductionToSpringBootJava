package com.example.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;
import lombok.NoArgsConstructor;

///////////---------SBD-7 ----- we moved 1 employee to the DB in this project....
///////////---------SBD-8 ----- we will move multiple/list of employees to the DB...

@Entity
@Data
@NoArgsConstructor
@Table(name = "Employee_System")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "Employee_Name", nullable = false, length = 100)
	private String name;

	@Column(name = "Employee_eMail", nullable = false, length = 100)
	private String email;

	@Column(name = "Employee_Salery", nullable = false, length = 100)
	private double salery;

	@Column(name = "Employee_Address", nullable = false, length = 100)
	private String address;

}

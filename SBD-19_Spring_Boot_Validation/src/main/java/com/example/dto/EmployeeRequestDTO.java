package com.example.dto;

import java.time.LocalDate;

import javax.validation.constraints.AssertFalse;
import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.PastOrPresent;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeRequestDTO {
//adding annotations pf springValidation here
	
	
	@NotNull(message ="Employee Name cannot be NULL") //cannot send null
	@NotEmpty(message = "Employee Name cannot be Empty") // cannot send blank, but it takes spaces...so we will have to use @NotBlank
	@NotBlank(message = "Employee Name Required")//cannot be blank,it requires
	private String name;
	
	@Min(value = 18, message = "Age must be above 18")
	@Max(value = 60, message = "Age must be below 60")
	private int age;
	
	@Email(message = "Invalid Email")
	private String email;
	
	@Positive(message = "Salary must be greater than 0")
	private double salary;
	
	@Pattern(regexp = "^[6-9][0-9]{9}$", message = "Invalid Indian Number")//regexp means format 
	private String phone;
	
	@Past
	//@PastOrPresent
	private LocalDate dateOfBirth;
	
	@AssertTrue
	//@AssertFalse
	private Boolean termsAndCondition;

}

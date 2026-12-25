package com.example.service;

import java.util.List;

import com.example.entity.Employee;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;

public interface EmployeeService {

	public String addEmployee(Employee employee);

	public String addStringAllEmployee(List<Employee> allEmp);

	public Employee getEmployeeById(int id);

	public List<Employee> getAllEmplaoyee();

	//---------paging
	public Iterable<Employee> getAllEmployeeByPage(int page, int size);

	public List<Employee> getEmployeeByIds(List<Integer> ids);

	public String deleteByObject(int id);

	public String deleteaLLEmployeeS(List<Integer> ids);

	public boolean isEmployeeAvailable(int id);

	public Employee updateEmployee(int id, Employee updatedEmployee);

	//----------jpa query 
	//findByName
	public List<Employee> getAllEmployeeByName(String name);
	//findBySaleryGreaterThan
	public List<Employee> getAllEmployeeBySaleryGreaterThan(double salery);
	//findByNameLike
	public List<Employee> getAllEmployeeByNameLike(String ch);
	//deleteByName
	public String deleteEmployeeByName(String name);
	
}

package com.example.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.dto.EmployeeRequestDTO;
import com.example.dto.EmployeeResponseDTO;
import com.example.entity.Employee;
import com.example.repo.EmployeeRepo;
import com.example.utils.EmployeeStatus;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	public EmployeeRepo empRepo;

	// ---------------------------model papper ka injection------------------
	@Autowired
	public ModelMapper mapper;

///---------------------------DTO----------------------------------------------------------------------------------------------------------
	public Employee registerEmployee(EmployeeRequestDTO employeeRequest) {

		Employee emp = new Employee();
		emp.setName(employeeRequest.getName());
		emp.setUsername(employeeRequest.getUsername());
		emp.setPassword(employeeRequest.getPassword());

		emp.setStatus(EmployeeStatus.ACTIVE);
		return empRepo.save(emp);
	}

	public EmployeeResponseDTO getEmployeeResponseById(int id) {
		Employee employee = empRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee Does Not Exist"));

		// model mapper

		EmployeeResponseDTO response = new EmployeeResponseDTO();
		/*
		 * response.setName(employee.getName());
		 * response.setUsername(employee.getUsername());
		 * response.setStatus(employee.getStatus());
		 */
		
		//---------------------------------use it here
		mapper.map(employee, response);

		return response;
	}

///-------------------------------------------------------------------------------------------------------------------------------------------------------------------
	@Override
	public String addEmployee(Employee employee) {

		Employee emp = empRepo.save(employee);

		return "Employee Saved : " + emp.getName();
	}

	@Override
	public String addStringAllEmployee(List<Employee> allEmp) {

		empRepo.saveAll(allEmp);

		return "ALL Employee Saved";
	}

	/*
	 * @Override public Employee getEmployeeById(int id) {
	 * 
	 * Employee employee = empRepo.findById(id).get();
	 * 
	 * return employee; }
	 */

	@Override
	public Employee getEmployeeById(int id) {

		Employee employee = empRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee Does not Exists"));

		return employee;
	}

	@Override
	public List<Employee> getAllEmplaoyee() {

		List<Employee> allEmp = (List<Employee>) empRepo.findAll();

		return allEmp;
	}

	@Override
	public List<Employee> getEmployeeByIds(List<Integer> ids) {

		Iterable<Employee> employees = empRepo.findAllById(ids);

		List<Employee> listOfEmployees = new ArrayList<Employee>();
		for (Employee employee : employees) {
			listOfEmployees.add(employee);
		}

		return listOfEmployees;
	}

	@Override
	public String deleteByObject(int id) {

		Employee employee = getEmployeeById(id);
		empRepo.delete(employee);

		return "Employee Delete";
	}

	@Override
	public String deleteaLLEmployeeS(List<Integer> ids) {

		List<Employee> listOfEmployees = getEmployeeByIds(ids);
		empRepo.deleteAll(listOfEmployees);

		return "ALL Employees Deleted ";
	}

	@Override
	public boolean isEmployeeAvailable(int id) {

		return empRepo.existsById(id);
	}

	@Override
	public Employee updateEmployee(int id, Employee updatedEmployee) {

		Employee existingEmployee = getEmployeeById(id);

		existingEmployee.setName(updatedEmployee.getName());
		Employee updatedEmp = empRepo.save(existingEmployee);

		return updatedEmp;
	}

	@Override
	public Iterable<Employee> getAllEmployeeByPage(int page, int size) {
		// ----------this was for paging
//		PageRequest page1 = PageRequest.of(page, size);
//		Page<Employee> empList = empRepo.findAll(page1);

		// ----------sorting
		// empRepo.findAll(Sort.by("name").ascending());
		// -----using --".and"
		// empRepo.findAll(Sort.by("name").ascending().and(Sort.by("salery")));

		// ------------both
		// PageRequest.of(page, size, Sort.by("name").ascending());

		return empRepo.findAll(PageRequest.of(page, size, Sort.by("name").ascending()));

	}

	// ----------jpa query
//findByName
	@Override
	public List<Employee> getAllEmployeeByName(String name) {

		return empRepo.findByName(name);
	}

//findBySaleryGreaterThan
	@Override
	public List<Employee> getAllEmployeeBySaleryGreaterThan(double salery) {

		return empRepo.findBySaleryGreaterThan(salery);
	}

//findByNameLike
	@Override
	public List<Employee> getAllEmployeeByNameLike(String ch) {

		return empRepo.findByNameLike(ch + "%");

	}

//deleteByName
	@Override
	public String deleteEmployeeByName(String name) {

		empRepo.deleteByName(name);
		return "Employees Deleted";
	}

//-------------------------------------------------------------------------------------
////Manual Sql query in jpa query methods
	@Override
	public List<Employee> getAllEmployeeByNameQueryExample(String name) {

		return empRepo.findAllEmployeeByNameQueryExample(name);
	}

	@Override
	public List<Employee> getAllEmployeeByMinAndMaxSalery(double min, double max) {

		return empRepo.findAllEmployeeByMinAndMaxSalery(min, max);
	}

}

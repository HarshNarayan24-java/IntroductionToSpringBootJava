package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.EmployeeRequestDTO;
import com.example.dto.EmployeeResponseDTO;
import com.example.entity.Employee;
import com.example.service.EmployeeService;
import com.example.service.EmployeeServiceImpl;

@RestController
public class EmployeeController {

	@Autowired
	public EmployeeService employeeService;

///-----------------------------DTO-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
	@PostMapping("/addEmployeeDTO")
	public ResponseEntity<Employee> registerEmployee(@RequestBody EmployeeRequestDTO EmployeeRequest) {

		Employee employee = employeeService.registerEmployee(EmployeeRequest);

		return new ResponseEntity<Employee>(employee,HttpStatus.CREATED);
	}
	
	@GetMapping("/getEmployeeByIdDTO/{id}")
	public ResponseEntity<EmployeeResponseDTO> getEmployeeByIdDTO(@PathVariable ("id") int id){
		
		EmployeeResponseDTO response = employeeService.getEmployeeResponseById(id);
		
		return new ResponseEntity<EmployeeResponseDTO>(response, HttpStatus.OK);
		
	}
	
///---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
	@PostMapping("/addEmployee")
	public String addEmployee(@RequestBody Employee employee) {

		return employeeService.addEmployee(employee);
	}

	@PostMapping("/addAllEmployee")
	public ResponseEntity<String> addAllEmployee(@RequestBody List<Employee> allEmp) {

		return new ResponseEntity<String>(employeeService.addStringAllEmployee(allEmp), HttpStatus.CREATED);

	}

	@GetMapping("/getEmployee/{id}")
	public ResponseEntity<Employee> getEmployee(@PathVariable("id") int id) {

		return new ResponseEntity<Employee>(employeeService.getEmployeeById(id), HttpStatus.OK);

	}

	@GetMapping("/getAllEmployee")
	public ResponseEntity<List<Employee>> getAllEmployee() {

		return new ResponseEntity<List<Employee>>(employeeService.getAllEmplaoyee(), HttpStatus.OK);

	}

	@GetMapping("/getAllEmployeeByPage")
	public Iterable<Employee> getAllEmployeeByPage(@RequestParam ("page") int page,
			                                       @RequestParam ("size") int size){
		
		return employeeService.getAllEmployeeByPage(page,size);
	}
	
	@GetMapping("/getAllEmployeeByIds")
	public List<Employee> getAllEmployeeByIds(@RequestBody List<Integer> ids) {

		return employeeService.getEmployeeByIds(ids);
	}

	@DeleteMapping("/deleteByObject/{id}")
	public String deleteEmployeeByObject(@PathVariable("id") int id) {

		return employeeService.deleteByObject(id);
	}
	
	@PutMapping("/updateEmployee/{id}")
	public Employee updateEmployee(@PathVariable ("id") int id, 
			                       @RequestBody Employee updatedEmployee) {
		
		return employeeService.updateEmployee(id, updatedEmployee);
		
	}
	
	@GetMapping("/getAllEmployeeByName")
	public List<Employee> getAllEmployeeByName(@RequestParam ("name") String name){
		
		return employeeService.getAllEmployeeByName(name);
	}
	
	@GetMapping("/getAllEmployeeBySaleryGreaterThan")
	public List<Employee> getAllEmployeeBySaleryGreaterThan(@RequestParam ("salery") double salery){
		
		return employeeService.getAllEmployeeBySaleryGreaterThan(salery);
	}
	
	@GetMapping("/getAllEmployeeByNameLike")
	public List<Employee> getAllEmployeeByNameLike(@RequestParam ("ch") String ch){
		
		return employeeService.getAllEmployeeByNameLike(ch);
	}
	
	@DeleteMapping("/deleteEmployeeByName")
	public String DeleteEmployeeByName(@RequestParam ("name") String name) {
		
		return employeeService.deleteEmployeeByName(name);
	}
	
	@GetMapping("/getAllEmployeeByNameQueryExample")
	public List<Employee> getAllEmployeeByNameQueryExample(@RequestParam ("name") String name){
		
		return employeeService.getAllEmployeeByNameQueryExample(name);
	}
	 
	@GetMapping("/getAllEmployeeByMinAndMaxSalery")
	public List<Employee> getAllEmployeeByMinAndMaxSalery(@RequestParam ("min") double min,
			                                              @RequestParam ("max") double max){
		return employeeService.getAllEmployeeByMinAndMaxSalery(min, max);
	}
}

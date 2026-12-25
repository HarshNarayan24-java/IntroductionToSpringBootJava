package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import javax.transaction.Transactional;

import com.example.entity.Employee;


@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

	// -----query methods are designed in repository

	//findByName
	public List<Employee> findByName(String name);
	//findBySaleryGreaterThan
	public List<Employee> findBySaleryGreaterThan(Double salery);
	//findByNameLike
	public List<Employee> findByNameLike(String ch);
	//deleteByName
	@Transactional
	@Modifying          //using this annotations to do modifications in the db table
	public void deleteByName(String name);
}

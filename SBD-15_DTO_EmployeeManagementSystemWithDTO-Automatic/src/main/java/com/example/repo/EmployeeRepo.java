package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

import javax.transaction.Transactional;

import com.example.entity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

	// -----query methods are designed in repository
    // findByName
	public List<Employee> findByName(String name);
    // findBySaleryGreaterThan
	public List<Employee> findBySaleryGreaterThan(Double salery);
    // findByNameLike
	public List<Employee> findByNameLike(String ch);
    // deleteByName
	@Transactional
	@Modifying // using this annotations to do modifications in the db table
	public void deleteByName(String name);

	
	// ------------Manual Sql query in jpa query methods using @Query annotation and
	// @Param
	@Query("SELECT e FROM Employee e WHERE e.name = :name")
	public List<Employee> findAllEmployeeByNameQueryExample(@Param("name") String name);
    // SELECT * FROM Employee WHERE salery BETWEEN :min AND :max
	@Query(value = "SELECT * FROM Employee_System WHERE Employee_Salery BETWEEN :min AND :max", nativeQuery = true)
	public List<Employee> findAllEmployeeByMinAndMaxSalery(@Param ("min") double min,
			                                               @Param ("max") double max);
}

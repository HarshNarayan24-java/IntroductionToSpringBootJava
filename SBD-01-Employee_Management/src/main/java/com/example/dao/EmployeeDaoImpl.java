package com.example.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.entity.Employee;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

	@Autowired
	public SessionFactory sf;

	@Override
	public void addEmployee(Employee employee) {

		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		session.save(employee);
		tx.commit();
		
		System.out.println("Employee Saved... :)");
	}

}

package com.msedcl.main.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.msedcl.main.entity.Employee;

@Repository
public class EmployeeRepositoryImpl1 implements EmployeeRepository {
	
	public EmployeeRepositoryImpl1() {
		System.out.println("Overloaded Constructor Called - EmployeeRepositoryImpl1");
		
	}

	@Override
	public Employee addNewEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Employee updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Employee getEmployeebyEmployeeId(int employeeId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Employee deleteEmployeebyEmployeeId(int employeeId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Employee> getEmployeebyEmployeeName(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public long getCountofEmployees() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public double maxSalaryDrawn() {
		// TODO Auto-generated method stub
		return 0;
	}

}

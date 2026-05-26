package com.msedcl.main.repository;

import java.util.List;

import com.msedcl.main.entity.Employee;

public class EmployeeRepositoryImpl implements EmployeeRepository {

	@Override
	public Employee addNewEmployee(Employee employee) {

		
		return employee;
	}

	@Override
	public Employee updateEmployee(Employee employee) {


		return employee;
	}

	@Override
	public Employee getEmployeebyEmployeeId(int employeeId) {
		Employee employee = null;
		return employee;
	}

	@Override
	public Employee deleteEmployeebyEmployeeId(int employeeId) {
		Employee employee = null;
		return employee;
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> employeeList =null;
		return employeeList;
	}

	@Override
	public List<Employee> getEmployeebyEmployeeName(String name) {
		
		List<Employee> employeeList =null;
		return employeeList;
	}
	
	@Override
	public long getCountofEmployees() {
		long count = 0;
		return count;
	}
	
	@Override
	public double maxSalaryDrawn() {
		double count = 0;
		return count;
	}

}

package com.msedcl.main.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.msedcl.main.entity.Employee;

@Repository
public interface EmployeeRepository {
	//Add new Employee
	Employee addNewEmployee(Employee employee);
	Employee updateEmployee(Employee employee);
	Employee getEmployeebyEmployeeId(int employeeId);
	Employee deleteEmployeebyEmployeeId(int employeeId);
	List<Employee> getAllEmployees();
	List<Employee> getEmployeebyEmployeeName(String name);
	long getCountofEmployees();
	double maxSalaryDrawn();
}

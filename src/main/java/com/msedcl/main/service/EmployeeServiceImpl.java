package com.msedcl.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.msedcl.main.entity.Employee;
import com.msedcl.main.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	private EmployeeRepository employeeRepository;  

	public EmployeeServiceImpl(@Qualifier("employeeRepositoryImpl") EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
		System.out.println("Overloaded Constructor Called - EmployeeServiceImpl");
	}

	@Override
	public Employee addNewEmployee(Employee employee) {		
		return employeeRepository.addNewEmployee(employee);
	}

	@Override
	public Employee updateEmployee(Employee employee) {
		return employeeRepository.updateEmployee(employee);
	}

	@Override
	public Employee getEmployeebyEmployeeId(int employeeId) {
		return employeeRepository.getEmployeebyEmployeeId(employeeId);
	}

	@Override
	public Employee deleteEmployeebyEmployeeId(int employeeId) {
		return employeeRepository.deleteEmployeebyEmployeeId(employeeId);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.getAllEmployees();
	}
	
	@Override
	public List<Employee> getEmployeebyEmployeeName(String name) {
		return employeeRepository.getEmployeebyEmployeeName(name);
	}

	@Override
	public long getCountofEmployees() {
		return employeeRepository.getCountofEmployees();
	}

	@Override
	public double maxSalaryDrawn() {
		return employeeRepository.maxSalaryDrawn();
	}

}

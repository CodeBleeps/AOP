package com.msedcl.main.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.msedcl.main.entity.Employee;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {
	private JdbcTemplate jdbcTemplate;

	private static final String ADD_NEW_EMPLOYEE_SQL = "INSERT INTO employee_details(employee_name,salary) values(?,?)";
	private static final String UPDATE_EXISTING_EMPLOYEE_SQL = "UPDATE employee_details set salary = ? WHERE employee_id = ?";
	private static final String DELETE_EXISTING_EMPLOYEE_SQL = "DELETE FROM employee_details WHERE employee_id = ?";
	private static final String SELECT_ALL_EMPLOYEE_SQL = "SELECT * FROM employee_details";
	private static final String SELECT_A_EMPLOYEE_SQL = "SELECT * FROM employee_details  WHERE employee_id = ?";
	

	public EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate) {
		System.out.println("Overloaded Constructor Called - EmployeeRepositoryImpl");
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	@Transactional
	public Employee addNewEmployee(Employee employee) {
		int rowsInserted = jdbcTemplate.update(ADD_NEW_EMPLOYEE_SQL, employee.getName(), employee.getSalary());

		if (rowsInserted > 0)
			return employee;
		else
			return null;

	}

	@Override
	public Employee updateEmployee(Employee employee) {
		int rowsUpdated = jdbcTemplate.update(UPDATE_EXISTING_EMPLOYEE_SQL, employee.getSalary(), employee.getEmployeeId());
		if (rowsUpdated > 0)
			return employee;
		else
			return null;
	}

	@Override
	public Employee getEmployeebyEmployeeId(int employeeId) {
		return jdbcTemplate.query(SELECT_A_EMPLOYEE_SQL, (rs, row) -> new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3)), employeeId).get(0);
	}

	@Override
	public Employee deleteEmployeebyEmployeeId(int employeeId) {
		Employee employee = null;
		int rowsDeleted = jdbcTemplate.update(DELETE_EXISTING_EMPLOYEE_SQL, employeeId);
		if (rowsDeleted > 0)
			return employee;
		else
			return null;
	}

	@Override
	public List<Employee> getAllEmployees() {
		return jdbcTemplate.query(SELECT_ALL_EMPLOYEE_SQL, (rs, row) -> new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3)));
	}

	@Override
	public List<Employee> getEmployeebyEmployeeName(String name) {

		List<Employee> employeeList = null;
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

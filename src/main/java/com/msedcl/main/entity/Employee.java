package com.msedcl.main.entity;

public class Employee {
	private int EmployeeId;
	private String name;
	private double salary;

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(int emplyoeeId, String name, double salary) {
		super();
		EmployeeId = emplyoeeId;
		this.name = name;
		this.salary = salary;
	}

	public int getEmployeeId() {
		return EmployeeId;
	}

	public void setEmployeeId(int emplyoeeId) {
		EmployeeId = emplyoeeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee :[" + EmployeeId + ", name=" + name + ", salary=" + salary + "]";
	}

}

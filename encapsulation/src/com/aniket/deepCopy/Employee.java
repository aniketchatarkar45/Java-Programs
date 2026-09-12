package com.aniket.deepCopy;

public class Employee 
{
	private String employeeName;
	private int employeeId;
	private double employeeSalary;
	
	public Employee(String employeeName, int employeeId, double employeeSalary) 
	{
		this.employeeName = employeeName;
		this.employeeId = employeeId;
		this.employeeSalary = employeeSalary;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public int getEmployeeId() {
		return employeeId;
	}	

	public double getEmployeeSalary() {
		return employeeSalary;
	}	
}

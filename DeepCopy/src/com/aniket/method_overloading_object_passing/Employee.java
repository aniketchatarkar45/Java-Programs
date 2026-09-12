package com.aniket.method_overloading_object_passing;

public class Employee 
{
	private int employeeId;
	private String employeeName;
	private double basicSalary;
	private double hRAPer;
	private double dAPer;
	
	public Employee(int employeeId, String employeeName, double basicSalary, double hRAPer, double dAPer) 
	{
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.basicSalary = basicSalary;
		this.hRAPer = hRAPer;
		this.dAPer = dAPer;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public double calculateGrossSalary()
	{
		return (basicSalary + hRAPer + dAPer);
	}
	
	
	
}

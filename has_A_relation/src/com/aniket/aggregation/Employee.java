package com.aniket.aggregation;

public class Employee 
{
	private String empName;
	private int empId;
	private double salary;
	
	public Employee(String empName, int empId, double salary) 
	{
		super();
		this.empName = empName;
		this.empId = empId;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [empName=" + empName + ", empId=" + empId + ", salary=" + salary + "]";
	}
}

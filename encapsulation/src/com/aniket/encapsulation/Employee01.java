package com.aniket.encapsulation;

public class Employee01 
{
	private int employeeNumber;
	private String employeeName;
	private double employeeSalary;
	
	public Employee01(int employeeNumber, String employeeName, double employeeSalary)
	{
		this.employeeNumber = employeeNumber;
		this.employeeName = employeeName;
		this.employeeSalary = employeeSalary;
	}

	public int getEmployeeNumber() {
		return employeeNumber;
	}

	public void setEmployeeNumber(int employeeNumber) {
		this.employeeNumber = employeeNumber;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public double getEmployeeSalary() {
		return employeeSalary;
	}

	public void setEmployeeSalary(double employeeSalary) {
		this.employeeSalary = employeeSalary;
	}
	
	
	public String getEmployeeDesignation(double updatedSalary)
	{
		if(updatedSalary >= 120000)
		{
			return employeeName = ""+employeeName+" is a HR Manager";
		}
		else if(updatedSalary >= 90000)
		{
			return employeeName = ""+employeeName+" is a Developer";
		}
		else if(updatedSalary >= 60000)
		{
			return employeeName = ""+employeeName+" is a Designer";
		}
		else
		{
			return employeeName = ""+employeeName+" is a Tester";
		}	
	}


	public String toString() 
	{
		return "\nEmployee01 [employeeNumber=" + employeeNumber + ", employeeName=" + employeeName + ", employeeSalary="
				+ employeeSalary + "]\n";
	}	
}

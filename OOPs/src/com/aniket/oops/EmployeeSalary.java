package com.aniket.oops;

public class EmployeeSalary 
{
	int empId;
	String empName;
	double empSalary;
	double hra;
	double da;
	double grossSalary;
	
	public void setData()
	{
		empId = Integer.parseInt(IO.readln("Enter Empolyee Id : "));
		empName = IO.readln("Enter Employee Name : ");
		empSalary = Double.parseDouble(IO.readln("Enter Employee Salary : "));
	}
	
	public void calculateSalary()
	{
		hra = (empSalary * 20) / 100;
		da = (empSalary * 10) / 100;
		grossSalary = empSalary + hra + da;
	}
	
	public void displaySalary()
	{
		IO.println("--------------- Employee Salary Details ----------------");
		IO.println("Employee Id   : "+empId);
		IO.println("Employee Name : "+empName);
		IO.println("Basic Salary  : "+empSalary);
		IO.println("HRA           : "+hra);
		IO.println("DA            : "+da);
		IO.println("Gross salary  : "+grossSalary);
	}
	
	public void main()
	{
		EmployeeSalary e1 = new EmployeeSalary();
		
		e1.setData();
		e1.calculateSalary();
		e1.displaySalary();
	}
}

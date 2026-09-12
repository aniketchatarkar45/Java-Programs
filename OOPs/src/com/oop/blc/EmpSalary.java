package com.oop.blc;

public class EmpSalary 
{
	int employeeId;
	String employeeName;
	char employeeGrade;
	double employeeSalary;
	
	public void setEmployeeData(int id, String name, char grade)
	{
		employeeId = id;
		employeeName = name;
		employeeGrade = grade;
	}
	
//	Assign Employee salary based on their Grade.
	public void calculateSalary()
	{		
		if(employeeGrade == 'A')
		{
			employeeSalary = 110000.09;
		}
		else if(employeeGrade == 'B')
		{
			employeeSalary = 71000.91;
		}
		else if(employeeGrade == 'C')
		{
			employeeSalary = 41000.12;
		}
		else if(employeeGrade == 'D')
		{
			employeeSalary = 21000.34;
		}
		else
		{
			employeeSalary = 0.0;
		}
	}
	
	public void getEmployeeData()
	{
		IO.println("Employee Id is     : "+employeeId);
		IO.println("Employee Name is   : "+employeeName);
		IO.println("Employee Grade is : "+employeeGrade);
		IO.println("Employee Salary is : "+employeeSalary);
	}
	
	
}

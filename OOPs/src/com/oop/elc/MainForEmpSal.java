package com.oop.elc;

import com.oop.blc.EmpSalary;

public class MainForEmpSal 
{
	public static void main(String []args)
	{
		EmpSalary e1 = new EmpSalary();
		
		int id = Integer.parseInt(IO.readln("Enter Emp Id : "));
		String name = IO.readln("Enter Emp Name : ");
		char grade = IO.readln("Enter Emp Grade : ").toUpperCase().charAt(0);
		
		e1.setEmployeeData(id, name, grade);
		e1.calculateSalary();
		e1.getEmployeeData();
	}
}

package com.aniket.encapsulation;

import java.util.*;

public class MainEmployee01 
{
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee Number : ");
		int number = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Employee Name : ");
		String name = sc.nextLine();
		System.out.print("Enter Employee Salary : ");
		double salary = sc.nextInt();
		
		
		Employee01 emp = new Employee01(number, name, salary);
		
		IO.println("\nEmployee Details:");
		
		IO.println(emp);
		
		System.out.print("Enter Increment Amount : ");
		double incrementAmount = sc.nextDouble();
		
		IO.println("\nUpdate Salary:");
		
		double updatedSalary = salary + incrementAmount;
		
		emp.setEmployeeSalary(updatedSalary);
		
		emp.getEmployeeDesignation(updatedSalary);
		
		IO.println(emp);
		
		IO.println(emp.getEmployeeName());
		
		sc.close();
	}
}

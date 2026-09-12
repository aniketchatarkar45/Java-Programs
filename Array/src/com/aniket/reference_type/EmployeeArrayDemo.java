package com.aniket.reference_type;

import java.util.Scanner;

record Employee1(int id, String name, double salary)
{
	
}

public class EmployeeArrayDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.print("Enter number of employees: ");
		int size = sc.nextInt();
		
		Employee1[] employees = new Employee1[size];
		
		for(int i=0; i<employees.length; i++)
		{
			IO.println();
			
			IO.println("Enter details for Employee "+(i+1)+": ");
			
			IO.print("Enter ID: ");
			int id = sc.nextInt();
			
			sc.nextLine();
			
			IO.print("Enter Name: ");
			String name = sc.nextLine();
			
			IO.print("Enter Salary: ");
			double salary = sc.nextDouble();
			
			employees[i] = new Employee1(id, name, salary);
		}
		
		IO.println();
		
		IO.println("===== Employee Details =====");
		for(Employee1 emp : employees)
		{
			IO.println(emp);
		}
		
		sc.close();
	}
}

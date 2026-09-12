package com.aniket.encapsulation;

import java.util.Scanner;

public class EmployeeMain 
{
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your Id : ");
		int id = sc.nextInt();
		
		sc.nextLine();
		
		System.out.print("Enter your Name : ");
		String name = sc.nextLine();
		
		System.out.print("Enter your Salary : ");
		double salary = sc.nextDouble();
		
		Employee emp1 = new Employee(id, name, salary);
		
		System.out.println(emp1);
		
		//Updation
		System.out.println("Enter your another Id : ");
		int newId = sc.nextInt();
		emp1.setId(newId);
		
		
		System.out.println("Enter Increment salary : ");
		int increment = sc.nextInt();
		emp1.setSalary(emp1.getSalary() + increment);
		
		System.out.println(emp1);
				
		sc.close();
	}
}

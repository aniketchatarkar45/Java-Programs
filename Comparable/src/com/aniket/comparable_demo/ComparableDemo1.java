package com.aniket.comparable_demo;

import java.util.Arrays;

record Employee(Integer id, String name) implements Comparable<Employee>
{
	@Override
	public int compareTo(Employee e2) 
	{
		return this.name.compareTo(e2.name);
	}
}

public class ComparableDemo1 
{
	public static void main(String[] args) 
	{
		Employee[] employees = new Employee[3];
		employees[0] = new Employee(222, "Scott");
		employees[1] = new Employee(333, "Aniket");
		employees[2] = new Employee(111, "Zain");
		
		IO.println("Original Data: ");
		for(Employee employee : employees)
		{
			IO.println(employee);
		}
		
		Arrays.sort(employees);
		
		IO.println("\nSorted data based on the Name:");
		for(Employee employee : employees)
		{
			IO.println(employee);
		}
	}
}

package com.aniket.supplier;

import java.util.function.Supplier;

record Employee(String name, String id, String designation)
{
	
}

public class SupplierDemo4 
{
	public static void main(String[] args) 
	{		
		Supplier<Employee> s4 = () ->
		{
			String name = IO.readln("Enter your name :");
			String id = IO.readln("Enter your id :");
			String designation = IO.readln("Enter your designation :");
			
			Employee emp = new Employee(name, id, designation);
			
			return emp;			
		};
		
		Employee e = s4.get();
		
		if(e.designation().equalsIgnoreCase("Developer"))
		{
			IO.println(e.name()+" working as "+e.designation()+" with RS.90000 salary.");
		}
		else if(e.designation().equalsIgnoreCase("Designer"))
		{
			IO.println(e.name()+" working as "+e.designation()+" with RS.70000 salary.");
		}
		else if(e.designation().equalsIgnoreCase("Hacker"))
		{
			IO.println(e.name()+" working as "+e.designation()+" with RS.40000 salary.");
		}
		else
		{
			System.err.println("Invalid Designation!!");
		}
	}
}

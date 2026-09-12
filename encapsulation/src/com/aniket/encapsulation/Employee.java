package com.aniket.encapsulation;

public class Employee 
{
	private int id;
	private String name;
	private double salary;
	
	public Employee(int id, String name, double salary)
	{
		if(id <= 0)
		{
			System.err.println("Id cannot be Zero or Negative..!");
			System.exit(0);
		}
		
		if(name == null || name.isBlank() || name.equals("null"))
		{
			System.err.println("Name cannot be Empty or Null..!");
			System.exit(0);
		}
		
		if(salary <= 0)
		{
			System.err.println("Salary cannot be Zero or Negative..!");
			System.exit(0);
		}
		
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public String toString() 
	{
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

	public int getId() 
	{
		return id;
	}

	public void setId(int id) 
	{
		this.id = id;
	}

	public String getName() 
	{
		return name;
	}

	public void setName(String name) 
	{
		this.name = name;
	}

	public double getSalary() 
	{
		return this.salary;
	}

	public void setSalary(double salary) 
	{
		if(salary <= this.salary)  
		{
			System.out.println("Increment amount cannot be Zero or Negative.!");
			System.exit(0);
		}
		
		this.salary = salary;
	}
}

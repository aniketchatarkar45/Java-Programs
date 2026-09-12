//Assignment : How to create an immutable class in java :

package com.aniket.polymorphism;

public class ImmutableClass 
{
	public static void main(String[] args)
	{
		Employee emp1 = new Manager("Gokul", 101, 50000.0, 12);
		IO.println("Manager Name: "+emp1.getName());
		IO.println("Employee ID: "+emp1.getId());
		IO.println("Manager Salary: "+emp1.getSalary());	
		IO.println("Team Size: "+((Manager) emp1).getTeamSize());
	}
}

sealed class Employee permits Manager, Developer, Hacker
{
	private final String name;
	private final int id;
	private final double salary;
	
	Employee(String name, int id, double salary)
	{
		this.name = name;
		this.id = id;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public int getId() {
		return id;
	}

	public double getSalary() {
		return salary;
	}	
}

final class Manager extends Employee
{
	private final int teamSize;
	
	Manager(String name, int age, double salary, int teamSize)
	{
		super(name, age, salary);
		this.teamSize = teamSize;
	}

	public int getTeamSize() {
		return teamSize;
	}
}

final class Developer extends Employee
{
	private final String programmingLanguage;
	private final String projectName;
	
	Developer(String name, int id, double salary, String programmingLanguage, String projectName)
	{
		super(name, id, salary);
		this.programmingLanguage = programmingLanguage;
		this.projectName = projectName;
	}

	public String getProgrammingLanguage() {
		return programmingLanguage;
	}

	public String getProjectName() {
		return projectName;
	}
}

final class Hacker extends Employee
{
	private final String specialization;
	
	Hacker(String name, int id, double salary, String specialization)
	{
		super(name, id, salary);
		this.specialization = specialization;
	}

	public String getSpecialization() {
		return specialization;
	}
}
package com.aniket.method_overloading_object_passing;

public class Manager 
{
	private int managerId;
	private String managerName;
	private double basicSalary;
	private double hRAPer;
	private double dAPer;
	
	public Manager(int managerId, String managerName, double basicSalary, double hRAPer, double dAPer) 
	{
		this.managerId = managerId;
		this.managerName = managerName;
		this.basicSalary = basicSalary;
		this.hRAPer = hRAPer;
		this.dAPer = dAPer;
	}
	
	public double calculateGrossSalary()
	{
		return (basicSalary + hRAPer + dAPer);
	}	
}

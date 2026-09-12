package com.aniket.deepCopy;

public class Manager 
{
	private String managerName;
	private int managerId;
	private double managerSalary;
	
	public Manager(Employee emp)
	{
		this.managerName = emp.getEmployeeName();
		this.managerId = emp.getEmployeeId();
		this.managerSalary = emp.getEmployeeSalary();
	}

	public String getManagerName() {
		return managerName;
	}

	public int getManagerId() {
		return managerId;
	}

	public double getManagerSalary() {
		return managerSalary;
	}

	public void setManagerSalary(double managerSalary) 
	{
		this.managerSalary += managerSalary;
	}
}

package com.aniket.method_overloading_object_passing;

public class TaxCalculation 
{
	public static void main(String[] args) 
	{
		TaxUtil task = new TaxUtil();
		
		Employee emp = new Employee(101, "Aniket", 60000.0, 10, 0);
		Manager man = new Manager(102, "Amol", 1030.0, 0, 0);
		Tainer tainer = new Tainer(103, "Sachin", 1001.0, 10, 10, 240, 30);
		Sourcing source = new Sourcing(104, "Sai", 1010.0, 10, 110, 50, 40, 30);
		
		double emp1 = task.calculateTax(emp);
		
		IO.println("Employee Tax : "+emp1);	
		
		double man1 = task.calculateTax(man);
		IO.println("Manager Tax : "+man1);
		
		double tainer1 = task.calculateTax(tainer);
		IO.println("Tainer Tax : "+tainer1);	
		
		double source1 = task.calculateTax(source);
		IO.println("Sourcing Tax : "+source1);
	}

}

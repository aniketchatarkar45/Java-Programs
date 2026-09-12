package com.aniket.method_overloading_object_passing;

public class TaxUtil 
{
	public double calculateTax(Employee e)
	{
		double empGrossSal = e.calculateGrossSalary();
		if(empGrossSal > 50000)
		{
			empGrossSal = empGrossSal * .20;
		}
		else
		{
			empGrossSal = empGrossSal * 0.05;
		}
		
		return empGrossSal;
	}
	
	public double calculateTax(Manager m)
	{
		double manGrossSal = m.calculateGrossSalary();
		if(manGrossSal > 50000)
		{
			manGrossSal = manGrossSal * .20;
		}
		else
		{
			manGrossSal = manGrossSal * 0.05;
		}
		
		return manGrossSal;
	}
		
	public double calculateTax(Tainer t)
	{
		double tainerGrossSal = t.calculateGrossSalary();
		if(tainerGrossSal > 50000)
		{
			tainerGrossSal = tainerGrossSal * .20;
		}
		else
		{
			tainerGrossSal = tainerGrossSal * 0.05;
		}
		
		return tainerGrossSal;
	}
	
	public double calculateTax(Sourcing s)
	{
		double sourceGrossSal = s.calculateGrossSalary();
		if(sourceGrossSal > 50000)
		{
			sourceGrossSal = sourceGrossSal * .20;
		}
		else
		{
			sourceGrossSal = sourceGrossSal * 0.05;
		}
		
		return sourceGrossSal;
	}
}

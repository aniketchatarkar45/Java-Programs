package com.aniket.insurance_premium_calculator;

public class InsuranceUtil
{
	public double calculateServiceTax(Customer cust)
	{
		double premium = cust.calculatePremium();
		
		if(premium > 30000)
		{
			return premium * 0.18;
		}
		else 
		{
			return premium * 0.05;
		}
	}
	
	public double calculateServiceTax(SeniorCitizen s1)
	{
		double premium = s1.calculatePremium();
		
		if(premium > 3000)
		{
			return premium * 0.18;
		}
		else
		{
			return premium * 0.05;
		}
	}
	
	public double calculateServiceTax(CorporateCustomer corpo)
	{
		double premium = corpo.calculatePremium();
		
		if(premium > 3000)
		{
			return premium * 0.18;
		}
		else
		{
			return premium * 0.05;
		}
	}
	
	public double calculateServiceTax(StudentCustomer stud)
	{
		double premium = stud.calculatePremium();
		
		if(premium > 3000)
		{
			return premium * 0.18;
		}
		else
		{
			return premium * 0.05;
		}
	}
}

package com.aniket.insurance_premium_calculator;

public class CorporateCustomer 
{
	private int customerId;
	private String customerName;
	private double basePremium;
	private double companyDiscount;
	
	public CorporateCustomer(int customerId, String customerName, double basePremium, double companyDiscount)
	{
		this.customerId = customerId;
		this.customerName = customerName;
		this.basePremium = basePremium;
		this.companyDiscount = companyDiscount;
	}
	
	public double calculatePremium()
	{
		return (basePremium - companyDiscount);
	}
}

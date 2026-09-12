package com.aniket.insurance_premium_calculator;

public class StudentCustomer 
{
	private int customerId;
	private String customerName;
	private double basePremium;
	private double scholarshipDiscount;
	
	public StudentCustomer(int customerId, String customerName, double basePremium, double scholarshipDiscount)
	{
		this.customerId = customerId;
		this.customerName = customerName;
		this.basePremium = basePremium;
		this.scholarshipDiscount = scholarshipDiscount;
	}
	
	public double calculatePremium()
	{
		return (basePremium - scholarshipDiscount);
	}

}

package com.aniket.insurance_premium_calculator;

public class Customer 
{
	private int customerId;
	private String customerName;
	private double basePremium;
	
	public Customer(int customerId, String customerName, double basePremium)
	{
		this.customerId = customerId;
		this.customerName = customerName;
		this.basePremium = basePremium;
	}
	
	public double calculatePremium()
	{
		return basePremium;
	}
}

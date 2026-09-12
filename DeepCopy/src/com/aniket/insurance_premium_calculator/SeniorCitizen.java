package com.aniket.insurance_premium_calculator;

public class SeniorCitizen 
{
	private int customerId;
	private String customerName;
	private double basePremium;
	private double healthCharge;
	
	public SeniorCitizen(int customerId, String customerName, double basePremium, double healthCharge)
	{
		this.customerId = customerId;
		this.customerName = customerName;
		this.basePremium = basePremium;
		this.healthCharge = healthCharge;
	}
	
	public double calculatePremium()
	{
		return (basePremium + healthCharge);
	}
}

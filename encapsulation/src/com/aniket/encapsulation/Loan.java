package com.aniket.encapsulation;

public class Loan 
{
	private double principal;
	private double interestRate;
	private int durationMonths;
	
	public Loan(double principal, double interestRate, int durationMonths)
	{
		if(principal <= 0 || interestRate <= 0 || durationMonths <= 0)
		{
			System.err.println("Principal OR InterestRate OR Duration must be Non-zero.!");
			System.exit(0);
		}
		
		
		this.principal = principal;
		this.interestRate = interestRate;
		this.durationMonths = durationMonths;		
	}

	public double getPrincipal() 
	{
		return principal;
	}

	public void setPrincipal(double principal) 
	{
		this.principal = principal;
	}

	public double getInterestRate() 
	{
		return interestRate;
	}

	public void setInterestRate(double interestRate) 
	{
		this.interestRate = interestRate;
	}

	public int getDurationMonths() 
	{
		return durationMonths;
	}

	public void setDurationMonths(int durationMonths) 
	{
		this.durationMonths = durationMonths;
	}
	
	
}

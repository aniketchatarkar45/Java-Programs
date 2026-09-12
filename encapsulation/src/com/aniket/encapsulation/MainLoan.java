package com.aniket.encapsulation;

public class MainLoan 
{
	public static void main(String []args)
	{
		double principal = Double.parseDouble(IO.readln("Enter Loan Amount : "));
		double rate = Double.parseDouble(IO.readln("Enter Interest Rate : "));
		int duration = Integer.parseInt(IO.readln("Enter number of months for Loan : "));
		
		Loan loan = new Loan(principal, rate, duration);
		
		IO.println("Principal: "+loan.getPrincipal());
		IO.println("Interest Rate (Yearly %): "+loan.getInterestRate());
		IO.println("Duration (Months): "+loan.getDurationMonths());
	}
}

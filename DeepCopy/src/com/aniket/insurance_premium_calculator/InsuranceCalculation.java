package com.aniket.insurance_premium_calculator;

import java.util.Scanner;

public class InsuranceCalculation 
{
	
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		
		Customer cust = new Customer(101, "Aniket", 50000.0);
		
		InsuranceUtil util = new InsuranceUtil();
		
		double tax = util.calculateServiceTax(cust);
		
		IO.println("Premium : "+cust.calculatePremium());
		IO.println("Tax : "+tax);
		
		sc.close();
	}
}



package com.aniket.exception_basics;

import java.util.Scanner;

public class DivisionExample 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.print("Enter dividend : ");
		int dividend = sc.nextInt();
		
		IO.print("Enter dividend : ");
		int divisor = sc.nextInt();
		
		performDivision(dividend, divisor);
		
		sc.close();
	}
	
	public static int performDivision(int dividend , int divisor)
	{
		int result = 0;
		
		try
		{
			result = dividend / divisor;
			IO.println("\nResult of division :"+result);
		}
		catch(ArithmeticException e)
		{
			IO.println("\nArithmeticException caught: Division by zero: dividend="+dividend+", divisor="+divisor);
		}
		
		return result;
	}
}

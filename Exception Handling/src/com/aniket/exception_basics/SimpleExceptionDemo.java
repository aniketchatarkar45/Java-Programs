package com.aniket.exception_basics;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SimpleExceptionDemo {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		try
		{
			IO.print("Enter first number: ");
			int a = sc.nextInt();
			
			IO.print("Enter second number: ");
			int b = sc.nextInt();
			
			IO.println("You entered a="+a+" and b="+b);
		}
		catch(InputMismatchException e)
		{			
			IO.println(e.getMessage());
			
			IO.println(e.toString());
			
			IO.println(e+" Please enter only integer numbers.");
			
			e.printStackTrace();
		}
		sc.close();
	}

}

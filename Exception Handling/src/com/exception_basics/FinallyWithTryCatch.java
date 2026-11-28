package com.exception_basics;

import java.util.InputMismatchException;
import java.util.Scanner;

public class FinallyWithTryCatch {

	public static void main(String[] args)
	{
		Scanner sc = null;
		
		try
		{
			sc = new Scanner(System.in);
			IO.print("Enter your Age :");
			int age = sc.nextInt();
			IO.println("Your Age is :"+age);
		}
		catch(InputMismatchException e)
		{
			IO.println("Catch Block");
			System.err.println("Input is not in a proper format");
		}
		finally
		{
			IO.println("Finally Block");
			sc.close();
		}

		IO.println("Main method completed !!!! ");
		

	}

}

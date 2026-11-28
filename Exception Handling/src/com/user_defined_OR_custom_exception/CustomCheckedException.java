package com.user_defined_OR_custom_exception;

import java.util.InputMismatchException;
import java.util.Scanner;

//Checked Exception
class InvalidAgeException extends Exception
{
	//Version Compatibility
	private static final long serialVersionUID = 1L;
	
	public InvalidAgeException()
	{
		
	}
	
	public InvalidAgeException(String errorMessage)
	{
		super(errorMessage);
	}
}

public class CustomCheckedException {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System. in);
		
		try(sc)
		{
			IO.print("Enter your Age :");
			int age = sc.nextInt();
			validateAge(age);
		}
		catch(InvalidAgeException e)
		{
			IO.println(e);
		}
		catch(InputMismatchException e)
		{
			IO.println("Input is not in a proper format");
		}
		catch(Exception e)
		{
			IO.println("General Exception");
		}		
	}
	
	public static void validateAge(int age) throws InvalidAgeException
	{
		if(age < 18) 
		{
			throw new InvalidAgeException("Age is Invalid");
		}
		else {
			IO.println("You are eligible for vote.");
		}
	}
}

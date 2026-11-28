package com.user_defined_OR_custom_exception;

import java.util.Scanner;

class GreaterMarksException extends RuntimeException //
{
	private static final long serialVersionUID = 1L;

	public GreaterMarksException()
	{
		
	}

	public GreaterMarksException(String errorMessage)
	{
		super(errorMessage);
	}
}

public class CustomUnCheckedException {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		try(sc)
		{
			System.out.println("Enter your Marks :");
			int marks = sc.nextInt();
			validateMarks(marks);
		}
		catch(GreaterMarksException e)
		{
			System.err.println("Your marks must not be greater than 100");
			e.printStackTrace();
		}
	}
	
	public static void validateMarks(int marks)
	{
		if(marks > 100)
		{
			throw new GreaterMarksException("Invalid Marks");			
		}
		else
		{
			System.out.println("Your Marks is :"+marks);
		}
	}
}

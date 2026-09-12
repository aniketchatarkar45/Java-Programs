package com.aniket.exception_basics;

import java.util.Scanner;

public class NullExceptionHandlingDemo 
{	
	public static void handleExceptions(String  str)
	{
		try
		{
			IO.println("Length of the input string: "+str.length());
			
			int num = Integer.parseInt(str);
			
			IO.println("Converted to integer: "+num);
		}
		catch(NumberFormatException e)
		{
			IO.println(e+"Input is not a valid integer.");
		}
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.println("Enter here: ");
		String str = sc.nextLine();
		
		handleExceptions(str);
		
		sc.close();
	}
}

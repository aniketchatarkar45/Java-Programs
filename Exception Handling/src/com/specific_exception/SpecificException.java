package com.specific_exception;

public class SpecificException {

	public static void main(String[] args) 
	{
		IO.println( "main method started");
		
		try
		{
			int size = Integer.parseInt(IO.readln("Enter the size of Array : "));
			int []arr = new int[size];
			
			IO.println("Length of the array is :"+arr.length);
			
		}
		catch(NegativeArraySizeException e)
		{
			System.err.println( "Array size must be a positive integer");
		}
		
		IO.println("main method completed");
	}
	

}

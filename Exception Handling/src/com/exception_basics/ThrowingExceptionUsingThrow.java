package com.exception_basics;

public class ThrowingExceptionUsingThrow {

	public static void main(String[] args) 
	{
		try
		{
			IO.println(10/0);
			
			throw new ArithmeticException("My error message.");
		}
		catch(Exception e) {
			IO.println("Catch Block");
			IO.print(e);
		}
	}

}

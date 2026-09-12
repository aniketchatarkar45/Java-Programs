package com.aniket.exception_basics;

public class IllegalStateExceptionDemo {

	public static void main(String[] args) 
	{
		IO.println("Calling throwIllegalException from main method:");
		
		throwIllegalStateException();
	}
	
	public static void throwIllegalStateException()
	{
		try
		{
			throw new IllegalStateException("My Exception");
		}
		catch(IllegalStateException objA)
		{
			System.out.println("Caught: "+objA);
		}
	}
}

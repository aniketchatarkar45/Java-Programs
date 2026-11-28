package com.rules_of_handling_exception;

public class Rule5 {

	static
	{
		try
		{
			throw new ArithmeticException();  //Valid
		}
		catch(ClassCastException e) 
		{
			
		}
	}
	
//	static
//	{
//		throw new ArithmeticException();  //Error
//	}
	
	
	public static void main(String[] args)
	{
		//E) Just like return keyword, we can't use throw keyword inside static and non static block to throw an exception object because all initializers must be executed normally

	}

}

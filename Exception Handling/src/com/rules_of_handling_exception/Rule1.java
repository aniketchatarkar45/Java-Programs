package com.rules_of_handling_exception;

public class Rule1 {

	public static void main(String[] args)
	{
		//A) If the try block does not throw any checked exception then in the corresponding catch block we can't handle checked exception. It will generate compilation error i.e "exception never thrown from the corresponding try statement".

		//For Checked exception. 
//		try
//		{
//	 		//try block is not throwing checked exception
//			//i.e. InterruptedException			
//		}
//		catch(InterruptedException e)    // Error
//		{
//				
//		}
		
		//For Unchecked Exception. [The above rule is not applicable for Unchecked Exception]
		try
		{
					
		}
		catch(ArithmeticException e)   //Valid
		{
				
		}

	}

}

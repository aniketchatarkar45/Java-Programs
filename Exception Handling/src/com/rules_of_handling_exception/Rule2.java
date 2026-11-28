package com.rules_of_handling_exception;

public class Rule2 {

	public static void main(String[] args)
	{
		//B) If the try block does not throw any exception then in the corresponding catch block we can write Exception OR Throwable because both are the super classes for all types of Exception whether it is checked or unchecked.
		try
		{
					
		}
		catch(Throwable e)  //Exception OR Throwable both are allowed
		{
					
		}

	}

}

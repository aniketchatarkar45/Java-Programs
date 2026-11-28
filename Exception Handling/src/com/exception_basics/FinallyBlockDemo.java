package com.exception_basics;

public class FinallyBlockDemo {

	public static void main(String[] args)
	{
		IO.println("Main method Started !!! ");

		try
		{
			IO.println("Inside try block");
			IO.println(10/0);
		}	
		finally
		{
			IO.println("Inside finally block");
		}


		IO.println("Main method Ended !!! ");
	}

}

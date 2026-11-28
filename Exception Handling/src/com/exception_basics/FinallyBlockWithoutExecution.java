package com.exception_basics;

public class FinallyBlockWithoutExecution {

	public static void main(String[] args) 
	{
		try
		{
			IO.println("try block");
			//IO.print1n(10/0);
			System.exit(0); //Must be executed then only finally block will not be executed
		}
		finally
		{
			IO.println("Finally block");
		}
	}

}

package com.exception_basics;

public class UserFriendlyMessage {

	public static void main(String[] args) 
	{
		try
		{
			Integer x = Integer.valueOf(IO.readln("Enter the value of x :"));
			Integer y = Integer.valueOf(IO.readln("Enter the value of y :"));
			Integer z = x/y;
			IO.println("Result is :"+z);
		}
		catch(Exception e)
		{
			System.err.println("Please don't put any zero here "+e);
		}
		
		IO.println( "Thank you, Plz visit again");
	}

}

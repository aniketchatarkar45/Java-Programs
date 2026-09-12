package com.aniket.exception_basics;

import java.util.Scanner;

public class ClassCastExceptionDemo 
{
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) 
	{
		handleClassCastException();
	}
	
	public static void handleClassCastException()
	{
		
		
		try
		{
			Object[] obj1 = new String[3];
			obj1[0] = "Hello";
			IO.println("Casting successful: "+obj1[0]);
			
			obj1[1] = 123;
			IO.println("Casting successful: "+obj1[1]);
			
			obj1[2] = "Java";
			IO.println("Casting successful: "+obj1[2]);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}

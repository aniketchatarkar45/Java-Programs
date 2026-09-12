package com.aniket.exception_basics;

import java.util.Scanner;

public class ClassNotFoundExceptionDemo 
{	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.print("Enter the class name to load: ");
		String load = sc.nextLine();
		
		Name name = new Name(load);
		
		sc.close();
	}
}

class Name
{
	public Name(String fname)
	{
		try
		{
			Class cls = Class.forName(fname);
			IO.println("Class Loaded Successfully : "+cls.getName());
		} 
		catch(ClassNotFoundException e)
		{
			IO.println(fname+" class is not available to load");
			e.printStackTrace();
		}
	}
}
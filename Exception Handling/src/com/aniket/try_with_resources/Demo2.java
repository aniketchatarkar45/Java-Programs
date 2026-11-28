package com.aniket.try_with_resources;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Demo2 {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);   //Scanner internally implementing Closeable
		try(sc)
		{
			IO.print("Enter your salary :");
			double salary = sc.nextDouble();
			IO.println("Your Salary is :"+salary);
		}
		catch(InputMismatchException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}

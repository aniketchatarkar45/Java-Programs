package com.aniket.exception_basics;

import java.util.Scanner;

public class ArrayIndexExceptionDemo {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

		int a[] = new int[2];
		a[0] = 10;
		a[1] = 20;
		
		IO.println("Enter the index: ");
		int index = sc.nextInt();
		
		try
		{
			IO.println(a[index]);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
			
			IO.println();
			
			System.out.println(e.toString());
			
			IO.println();
			
			IO.println("You tried to access an invalid array index. Please check the index range.");
			
			IO.println();
			
			e.printStackTrace();
		}
		
		sc.close();

	}

}

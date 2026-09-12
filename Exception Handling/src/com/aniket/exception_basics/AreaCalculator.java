package com.aniket.exception_basics;

import java.util.Scanner;

public class AreaCalculator 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		IO.println("Enter the length: ");
		double length = sc.nextDouble();
		
		IO.println("Enter the width: ");
		double width = sc.nextDouble();
		
		calculateArea(length, width);
		
		sc.close();
	}
	
	public static double calculateArea(double length, double width)
	{
		try{
			if(length <= 0 || width <= 0)
			{
				throw new IllegalArgumentException();
			}
			double area = length * width;
			IO.println("Area of rectangle with length "+length+" and width "+width+" is: "+area);
		} 
		catch(Exception e) {
			System.err.println("Error: Length and width must be > 0");
		}
		return 0.0;
	}

}

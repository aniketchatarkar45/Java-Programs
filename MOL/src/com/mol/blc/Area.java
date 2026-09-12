package com.mol.blc;

import java.util.Scanner;

public class Main
{
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		
		Area area = new Area();
		
		System.out.println("Enter your Choice : ");
		int choice = sc.nextInt();
		
		switch(choice)
		{
			case 1 ->
			{
				System.out.println("Enter Side : ");
				int s = sc.nextInt();
				area.calculateArea(s);
			}
			case 2 ->
			{
				System.out.println("Enter length : ");
				int l = sc.nextInt();
				System.out.println("Enter width : ");
				int w = sc.nextInt();
				area.calculateArea(l, w);
				
			}
			case 3 ->
			{
				System.out.println("Enter base : ");
				int b = sc.nextInt();
				System.out.println("Enter height : ");
				int h = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter shape : ");
				String s = sc.nextLine();
				area.calculateArea(b, h, s);
			}
			default -> System.out.println("Invalid Choice!!!");
		}
	}
}

class Area 
{
	public static void calculateArea(int side)
	{
		double areaOfSquare = side * side;
		System.out.println("Area Of Square = "+areaOfSquare);
	}
	public static void  calculateArea(int length, int width)
	{
		double areaOfReactangle = length * width;
		System.out.println("Area of Reactangle = "+areaOfReactangle);
	}
	public static void calculateArea(int base, int height, String shape)
	{
		double areaOfTriangle = (base * height) / 2;
		System.out.println("Area of Triangle = "+areaOfTriangle);
	}
}

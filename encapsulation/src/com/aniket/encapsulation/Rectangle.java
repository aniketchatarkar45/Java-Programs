package com.aniket.encapsulation;

public class Rectangle 
{
	private double height;
	private double width;
	
	public Rectangle(double height, double width)
	{
		//validations
		if(height <= 0 || width <= 0)
		{
			System.err.println("Height or Width Must be Non-zero");
			System.exit(0);
		}
		
		this.height = height;
		this.width = width;
	}
	
	public double getArea()
	{
		double areaOfRect = (height * width);
		return areaOfRect;
	}
	
	public double getPerimeter()
	{
		double perimeter = (height * 2) + (width * 2);
		return perimeter;
	}
}

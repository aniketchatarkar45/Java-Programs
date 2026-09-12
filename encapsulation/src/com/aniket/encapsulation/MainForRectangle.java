package com.aniket.encapsulation;

public class MainForRectangle 
{
	public static void main(String []args)
	{
		double height = Double.parseDouble(IO.readln("Enter Height : "));
		double width = Double.parseDouble(IO.readln("Enter width : "));
		Rectangle rect = new Rectangle(height, width);
		
		IO.println("Area: "+rect.getArea());
		IO.println("Perimeter: "+rect.getPerimeter());
	}
}

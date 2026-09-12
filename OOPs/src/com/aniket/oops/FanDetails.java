package com.aniket.oops;

public class FanDetails
{
	String name;
	int wings;
	String type;
	double price;
	String color;
	int hp;
	double weight;
	
	public void switchOn()
	{
		IO.println("Fan is rotating.!");
	}
	
	public void switchOff()
	{
		IO.println("Fan is Stopped!");
	}
	
	
	public void description()
	{
		IO.println("Fan name is "+name);
		IO.println("It contains "+wings+" wings");
		IO.println("Fan type is "+type);
		IO.println("This fan have "+color+" color");
		IO.println("Fan weight around "+weight+" KG's");
		IO.println("Fan HP is "+hp);
		IO.println("Fan final price is : "+price);
	}
}

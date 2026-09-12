package com.aniket.oops;

public class HumanInfo
{
	char name;
	int age;
	String gender;
	String color;
	double height;
	double weight;
	boolean job;
	
	public void setData() 
	{
		name = IO.readln("Enter your Name : ").charAt(0);
		age = Integer.parseInt(IO.readln("Enter your age : "));
		gender = IO.readln("Enter your Gender : ");
		color = IO.readln("Enter your color : ");
		height = Double.parseDouble(IO.readln("Enter your Height : "));
		weight = Double.parseDouble(IO.readln("Enter your Weight : "));
		job = Boolean.parseBoolean(IO.readln("Enter have Job : "));
	}
	
	public void aboutName()
	{
		if(name == 'A') 
		{
			IO.println("Your name start with A means your are the Rarest person.");
		}
	}
	
	
	public void ageGroup()
	{
		if(age > 60)
		{
			IO.println(name+" Your age is "+age+" You're Senior citizen");
		}
		else if(age > 40)
		{
			IO.println(name+" Your age is "+age+" You're Adult");
		}
		else if(age > 25)
		{
			IO.println(name+" Your age is "+age+" You're Younger adult");
		}
		else if(age > 12 && age < 20)
		{
			IO.println(name+" Your age is "+age+" You're Teenager");
		}
		else
		{
			IO.println(name+" Your age is "+age+" You're Children");
		}
	}
}

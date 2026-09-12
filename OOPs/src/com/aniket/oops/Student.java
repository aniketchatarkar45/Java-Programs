package com.aniket.oops;

public class Student 
{
	String name;
	int id;
	double height;
	
	public void talk()
	{
		System.out.println("Hello everyone..! My name is "+name);
		System.out.println("My id is "+id+" and my Height is "+height);
	}
	
	public void writeExam()
	{
		System.out.println("Hii guys, I am "+name+" every saturday I need to write exam");
	}
	
	public void walk()
	{
		System.out.println("After exam I am going for long walk and enjoy my Sunday");
	}
}

package com.aniket.oops;

public class DogDetails 
{	
	String name;
	String color;
	String breed;
	int age;
	double weight;
	double height;
	
	public void run()
	{
		System.out.println("Hii guys, My name is "+name+" and I am continuously running without any reason");
	}
	
	public void bark()
	{
		System.out.println("Bhu Bhuu, It warning before attack");
	}
	
	public void bite()
	{
		System.out.println("Bhu$ bhu!!, if you ignore my warning");
	}
	
	public void sleep()
	{
		System.out.println("GN, I am feeling sleepy.");
	}
	
	public void personalInfo()
	{
		System.out.println("Dog name : "+name);
		System.out.println("Dog color : "+color);
		System.out.println("Dog Breed : "+breed);
		System.out.println("Dog Age : "+age);
		System.out.println("Dog Height : "+height);
		System.out.println("Dog Weight : "+weight);
	}

}

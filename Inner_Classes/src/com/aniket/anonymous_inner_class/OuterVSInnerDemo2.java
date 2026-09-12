package com.aniket.anonymous_inner_class;


class Outer1
{
	String name;
		
	public Outer1(String name)
	{
		super();
		this.name = name;
	}

	public void displayAllData()
	{
		IO.println("Outer Name : "+this.name);
		IO.println("Inner Name : "+in.name);
		IO.println("Inner Age : "+in.age);		
	}

	class Inner
	{
		String name;
		int age;
		
		public Inner(String name, int age)
		{
			this.name = name;
			this.age = age;
		}	
	}
	
	Inner in = new Inner("Aniket", 21);	
}


public class OuterVSInnerDemo2 
{
	public static void main(String[] args) 
	{
		Outer1 out = new Outer1("Hello");
		out.displayAllData();
	}

}

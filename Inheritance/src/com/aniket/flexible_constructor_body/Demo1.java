package com.aniket.flexible_constructor_body;

public class Demo1 
{

	public static void main(String[] args) 
	{
		String name = IO.readln();
		
		Puppy p = new Puppy(name);
		IO.println("Dog name is : "+p.getName());
	}

}

class Animal
{
	protected String name;
	
	public Animal(String name)
	{
		this.name = name;
	}
}

class Dog extends Animal
{
	public Dog(String name)
	{
		super(name);
	}
}

class Puppy extends Dog
{
	public Puppy(String name)
	{
		if(name == null)
		{
			IO.println("Invalid name");
			System.exit(0);
		}
		super(name);
	}
	
	public String getName()
	{
		return this.name;
	}
}
package com.aniket.reference_type;

interface Vehicle1
{
	void run();
}

class Car implements Vehicle1
{
	@Override
	public void run() 
	{
		IO.println("Car is Running...");
	}	
}

class Bike implements Vehicle1
{
	@Override
	public void run() 
	{
		IO.println("Bike is Running...");
	}
}


public class Vehicle 
{
	public static void main(String[] args) 
	{
		Vehicle1[] vehicles = new Vehicle1[2];
		
		vehicles[0] = new Car();
		vehicles[1] = new Bike();
		
		for(Vehicle1 vehicle : vehicles)
		{
			vehicle.run();
		}
		
		
		
		//Adding the integer Value
		Object[] arr = {10, 10.20, "aniket", 'A', 35, null};
		
		int sum = 0;
		
		for(Object x : arr)
		{
			if(x instanceof Integer)
			{
				sum = sum + (int) x;
			}
		}
		
		IO.println("Sum is : "+sum);
	}
}

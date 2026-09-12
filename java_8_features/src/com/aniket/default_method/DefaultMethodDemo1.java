package com.aniket.default_method;

interface Vehicle
{
	public abstract void start();
	
	public abstract void stop();
		
	default void digitalMeter()
	{
		IO.print("General DM");
	}
}

class Car implements Vehicle
{
	@Override
	public void start()
	{
		IO.println("Car engine Started");
	}

	@Override
	public void stop() 
	{
		IO.println("Car engine Stopped");
	}
	
	@Override
	public void digitalMeter()
	{
		IO.println("Car has a DM");
	}
}

class Bike implements Vehicle
{
	@Override
	public void start()
	{
		IO.println("Bike engine Started");
	}

	@Override
	public void stop() 
	{
		IO.println("Bike engine Stopped");
	}
}

public class DefaultMethodDemo1 
{
	public static void main(String[] args) 
	{
		Vehicle vehicle1 = new Car();
		vehicle1.start(); vehicle1.stop(); vehicle1.digitalMeter();
		
		Vehicle vehicle2 = new Bike();
		vehicle2.start(); vehicle2.stop();		
	}
}

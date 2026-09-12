package com.aniket.factory_design_pattern;

public class FactoryDesignPatternDemo2 
{
	public static void main(String[] args) 
	{
		String type = IO.readln("Enter Vehicle Type: ");
		
		VehicleFactory factory = new VehicleFactory();
		Vehicle veh = factory.getVehicle(type);
		veh.start();
		veh.stop();
		veh.digitalMeter();
	}
}

class VehicleFactory{
	public Vehicle getVehicle(String type){
		if(type.equalsIgnoreCase("car")){
			return new Car();
		}
		else if(type.equalsIgnoreCase("bike")){
			return new Bike();
		}
		else if(type.equalsIgnoreCase("truck")){
			return new Truck();
		}
		else {
			return null;
		}
	}
}

sealed interface Vehicle permits Car, Bike, Truck{
	void start();
	void stop();
	
	default void digitalMeter()
	{
		IO.println("Digital Meter is not there");
	};
}

non-sealed class Car implements Vehicle{
	@Override
	public void start(){
		IO.println("Car is Started...");
	}
	
	@Override
	public void stop(){
		IO.println("Car is Stopped... ");
	}	
	
	@Override
	public void digitalMeter()
	{
		IO.println("Car have Digital Meter...");
	}
}

non-sealed class Bike implements Vehicle{
	@Override
	public void start(){
		IO.println("Bike is Started...");
	}
	
	@Override
	public void stop(){
		IO.println("Bike is Stopped... ");
	}	
}

non-sealed class Truck implements Vehicle{
	@Override
	public void start(){
		IO.println("Truck is Started...");
	}
	
	@Override
	public void stop(){
		IO.println("Truck is Stopped... ");
	}
	
	@Override
	public void digitalMeter()
	{
		IO.println("Truck have Digital Meter...");
	}
}
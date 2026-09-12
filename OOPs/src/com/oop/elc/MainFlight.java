package com.oop.elc;

import com.oop.blc.Flight;

public class MainFlight 
{
	public static void main(String []args)
	{
		Flight f1 = new Flight();
		
		int id = Integer.parseInt(IO.readln("Enter Flight Id : "));
		String name = IO.readln("Enter Airline Name : ");
		double price = Double.parseDouble(IO.readln("Enter Ticket Price (Per ticket) : "));
		
		f1.setFlightData(id, name, price);
		f1.flightClass();
		IO.println(f1.getFlightData());
	}
}

package com.oop.blc;

public class Flight 
{
	int flightId;
	String airlineName;
	double ticketPrice;
	String flightClass;
	
	public void setFlightData(int id, String name, double price)
	{
		flightId = id;
		airlineName = name;
		ticketPrice = price;
	}
	
	public void flightClass()
	{
		if(ticketPrice >= 50000)
		{
			flightClass = "First class";
		}
		else if(ticketPrice >= 30000)
		{
			flightClass = "Business class";
		}
		else if(ticketPrice >= 10000)
		{
			flightClass = "Premium Economy";
		}
		else 
		{
			flightClass = "Economy";
		}
	}
	
	public String getFlightData() 
	{
		return ("Flight Id is: " +flightId+ ", \nAirline Name is: " +airlineName+ ", \nTicket Price  is: "+ticketPrice+", \nYour class is: "+flightClass);
	}
}

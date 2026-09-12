package com.aniket.polymorphism;

public class RideBookingApplication
{

	public static void main(String[] args) 
	{
		Ride ride1 = new BikeRide();
		
		Ride ride2 = new CabRide();
		
		Ride ride3 = new AutoRide();

		rideBooking(ride1, ride2,  ride3);
	}
	
	public static void rideBooking(Ride ...rides)
	{
		for(Ride ride : rides)
		{
			ride.bookRide();
		}
	}

}

class Ride
{
	public void bookRide()
	{
		IO.println("Booking a ride...");
	}
}

class BikeRide extends Ride
{
	@Override
	public void bookRide()
	{
		IO.println("Bike ride booked.");
	}
}

class CabRide extends Ride
{
	@Override
	public void bookRide()
	{
		IO.println("Cab ride booked.");
	}
}

class AutoRide extends Ride
{
	@Override
	public void bookRide()
	{
		IO.println("Auto ride booked.");
	}
}
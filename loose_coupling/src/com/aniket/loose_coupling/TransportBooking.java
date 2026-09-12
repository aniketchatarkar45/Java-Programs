package com.aniket.loose_coupling;

public class TransportBooking {

	public static void main(String[] args) 
	{
		int choice = Integer.parseInt(IO.readln("Enter Your Choice : "));
		
		Transport type;
		
		switch(choice)
		{
			case 1 ->
			{
				type = new Bus();
				TransportBooking.TravelAgency(type);
			}
			case 2 ->
			{
				type = new Train();
				TransportBooking.TravelAgency(type);
			}
			case 3 ->
			{
				type = new Flight();
				TransportBooking.TravelAgency(type);
			}
		}
	}
	
	public static void TravelAgency(Transport mode)
	{
		String origin = IO.readln("Enter Origin : ");
		String destination = IO.readln("Enter Destination : ");
		long phone = Long.parseLong(IO.readln("Enter you Phone Number : "));
		int distance = Integer.parseInt(IO.readln("Enter Distance : "));
		
		mode.book(origin, destination, phone, distance);
		IO.println("Total Fare : "+mode.calculateTicketPrice());	
		
		mode.cancel();
	}
}

sealed interface Transport permits Bus, Train, Flight
{
	public abstract void book(String origin, String destination, long mobileNumber, int distance);
	
	public abstract void cancel();
	
	public abstract double calculateTicketPrice();
	
	public abstract double refund();
}

non-sealed class Bus implements Transport
{
	int distance = 0;
	
	@Override
	public void book(String origin, String destination, long mobileNumber, int distance) 
	{
		this.distance = distance;
		
		IO.println("Bus Ticket booked Successfully From "+origin+" To "+destination);
	}
	
	@Override
	public double calculateTicketPrice()
	{
		double totalFare = 0.0;
		
		if(distance >= 500)
		{
			totalFare = (3 * distance);
		}
		else if(distance >= 300)
		{
			totalFare = (2 * distance);
		}
		else if(distance >= 150){
			totalFare = (1.5 * distance);
		}
		else 
		{
			totalFare = (1 * distance);
		}	
		
		return totalFare;
	}

	@Override
	public void cancel() 
	{
		System.err.println("Bus Ticket cancelled");
		IO.println("Your amount is refended including 10% GST : "+this.refund());
	}
	
	@Override
	public double refund()
	{ 
		return (this.calculateTicketPrice() * 0.50); 
	}
}

non-sealed class Train implements Transport
{	
	int distance = 0;
	
	@Override
	public void book(String origin, String destination, long mobileNumber, int distance) 
	{
		this.distance = distance;
		
		IO.println("Train Ticket booked Successfully From "+origin+" To "+destination);
	}
	
	@Override
	public double calculateTicketPrice()
	{
		double totalFare = 0.0;
		
		if(distance >= 1000)
		{
			totalFare = (1 * distance);
		}
		else if(distance >= 750)
		{
			totalFare = (1.25 * distance);
		}
		else if(distance >= 500){
			totalFare = (1.50 * distance);
		}
		else 
		{
			totalFare = (2 * distance);
		}	
		
		return totalFare;
	}

	@Override
	public void cancel() 
	{
		System.err.println("Train Ticket cancelled");
		IO.println("Your amount is refended including 10% GST : "+this.refund());
	}
	
	@Override
	public double refund()
	{ 
		return (this.calculateTicketPrice() * 0.70); 
	}
}

non-sealed class Flight implements Transport
{
	int distance = 0;
	
	@Override
	public void book(String origin, String destination, long mobileNumber, int distance) 
	{
		this.distance = distance;
		
		IO.println("Flight Ticket booked Successfully From "+origin+" To "+destination);
	}
	
	@Override
	public double calculateTicketPrice()
	{
		double totalFare = 0.0;
		
		if(distance >= 2000)
		{
			totalFare = (10 * distance);
		}
		else if(distance >= 1500)
		{
			totalFare = (12 * distance);
		}
		else if(distance >= 1000){
			totalFare = (14 * distance);
		}
		else 
		{
			totalFare = (18 * distance);
		}		
		
		return totalFare;
	}

	@Override
	public void cancel() 
	{
		System.err.println("Flight Ticket cancelled");
		IO.println("Your amount is refended including 10% GST : "+this.refund());
	}
	
	@Override
	public double refund()
	{ 
		return (this.calculateTicketPrice() * 0.90); 
	}
}
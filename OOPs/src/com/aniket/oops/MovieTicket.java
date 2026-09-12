package com.aniket.oops;

public class MovieTicket 
{
	double ticketPrice;
	String movieName;
	int sitNumber;
	String streamingLanguage;
	
	public void setData()
	{
		movieName = IO.readln("Enter Movie name : ");
		sitNumber = Integer.parseInt(IO.readln("Enter sit Number : "));
		ticketPrice = Double.parseDouble(IO.readln("Enter Price (per ticket) : "));
		streamingLanguage = IO.readln("Enter Movie streaming Language : ");
	}
	
	public void bookTicket()
	{
		IO.println("Sit number "+sitNumber+" is Booked");
	}
	public void cancelTicket()
	{
		IO.println("Ticket Canceled");
	}
	
	public void getData()
	{
		IO.println("----------- Ticket Information ------------");
		
		IO.println("Movie Name      : "+movieName);
		IO.println("Sit Number      : "+sitNumber);
		IO.println("Ticket Price    : "+ticketPrice);
		IO.println("Stream Language : "+streamingLanguage);
	}
	
	void main()
	{
		MovieTicket m1 = new MovieTicket();
		
		m1.setData();
		m1.bookTicket();
		m1.cancelTicket();
		m1.getData();	
	}
}

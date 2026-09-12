package com.aniket.insurance_premium_calculator;

import java.util.*;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc =new Scanner(System.in);

       String id = sc.nextLine();
       String cname = sc.nextLine();
       String movie =  sc.nextLine();
       sc.nextLine();
       double tprice =  sc.nextDouble();
       double sprice =  sc.nextDouble();
       sc.nextLine();
       String snackName =  sc.nextLine();

       MovieBooking movie1 = new MovieBooking(id, cname, movie, tprice, sprice, snackName);

       MovieBooking movie2 = new MovieBooking(movie1);
       
       String snackname =  sc.nextLine();
    //    sc.nextLine();
       double snackprice =  sc.nextDouble();

       movie2.addSnack(snackname, snackprice);

       IO.println("Original Booking:");
       movie1.displayBookling();

       IO.println("Copied Booking:");
       movie2.displayBookling();
    }
}

class MovieBooking
{
    private String bookingId;
    private String customerName;
    private String movieName;
    private double ticketPrice;
    private double snackPrice;
    private String snackName;

    public MovieBooking(String bookingId, String customerName, String movieName, double ticketPrice, double snackPrice, String snackName)
    {
    	if(bookingId.length() < 3)
    	{
    		IO.println("Error booking id");
    		System.exit(0);
    	}
    	if(customerName.length() < 3)
    	{
    		IO.println("Error cust name");
    		System.exit(0);
    	}
    	if(movieName.length() < 3)
    	{
    		IO.println("Error movie name");
    		System.exit(0);
    	}
    	if(ticketPrice < 0)
    	{
    		IO.println("Ticket price cannot be negative");
    		System.exit(0);
    	}
    	if(snackPrice < 0)
    	{
    		IO.println("Snack price cannot be negative");
    		System.exit(0);
    	}
    	
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.snackPrice = snackPrice;
        this.snackName = snackName;
    }

    public MovieBooking(MovieBooking m)
    {
        this.bookingId = m.bookingId;
        this.customerName = m.customerName;
        this.movieName = m.movieName;
        this.ticketPrice = m.ticketPrice;
        this.snackPrice = m.snackPrice;
        this.snackName = m.snackName;
    }

    public void addSnack(String name, double price)
    {
        this.snackName = name;
        this.snackPrice = price;
        this.ticketPrice = snackPrice;
    }

    public void displayBookling()
    {
        IO.println("Booking ID: "+bookingId);
        IO.println("Customer: "+customerName);
        IO.println("Movie: "+movieName);
        IO.println("Snack: "+snackName);
        IO.println("Total Price: "+ticketPrice);
    }
}


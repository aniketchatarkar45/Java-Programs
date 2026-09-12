package com.aniket.loose_coupling;

public class OrderTracking 
{

	public static void main(String[] args) 
	{
		OrderService(new EmailNotifier(), new SMSNotifier());
	}
	
	public static void OrderService(Notifier ...nots)
	{
		for(Notifier not : nots)
		{
			if(not instanceof EmailNotifier)
			{
				not.send("Your order has been shipped!");
			}
			else
			{
				not.send("Your OTP is 123456");
			}
		}
	}
}

interface Notifier
{
	void send(String message);
}

class EmailNotifier implements Notifier
{
	@Override
	public void send(String message) 
	{
		IO.println("Sending Email: "+message);
	}
}

class SMSNotifier implements Notifier
{
	@Override
	public void send(String message) 
	{
		IO.println("Sending SMS: "+message);
	}
}
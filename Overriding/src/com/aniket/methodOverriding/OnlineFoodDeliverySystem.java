package com.aniket.methodOverriding;

public class OnlineFoodDeliverySystem 
{
	public static void main(String[] args) 
	{
		
		Restaurant r1 = new ZomatoRestaurant("Zomato");
		Restaurant r2 = new SwiggyRestaurant("Swiggy");
		
		r1.deliveryTime();
		
		System.out.println("-------------------------");
		
		r2.deliveryTime();
	}
}

class Restaurant
{
	String restaurantName;
	
	public Restaurant(String restaurantName)
	{
		this.restaurantName = restaurantName;
	}
	
	public void deliveryTime()
	{
		System.out.print("Delivery time depends on restaurant.");
	}
}

class ZomatoRestaurant extends Restaurant
{
	public ZomatoRestaurant(String restaurantName)
	{
		super(restaurantName);
	}
	
	@Override
	public void deliveryTime()
	{
		System.out.println("Restaurant Name : "+restaurantName);
		System.out.println("Delivery time: 30 Minuts.");
	}
}

class SwiggyRestaurant extends Restaurant
{
	public SwiggyRestaurant(String restaurantName)
	{
		super(restaurantName);
	}
	
	@Override
	public void deliveryTime()
	{
		System.out.println("Restaurant Name : "+restaurantName);
		System.out.println("Delivery time: 25 Minuts.");
	}
}
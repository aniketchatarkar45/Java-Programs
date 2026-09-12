package com.aniket.oops;

import java.util.Scanner;

public class Car 
{
	String carNumber;
	String brand;
	double price;
	
	public void setCarData()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your Car number : ");
		carNumber = sc.nextLine();
		
		System.out.println("Enter your car Brand : ");
		brand = sc.nextLine();
		
		System.out.println("Enter your Car Price : ");
		price = sc.nextDouble();
	}
	
	public void starCar()
	{
		IO.println(brand+" is Started..!!");
	}
	
	public void stopCar()
	{
		IO.println(brand+" is Stopped..!!");
	}
	
	public void showCarInfo()
	{
		IO.println("-------------- Car Inforamtion ---------------");
		IO.println("Car Number : "+carNumber);
		IO.println("Brand Name : "+brand);
		IO.println("Car Price : "+price);
	}
	
}

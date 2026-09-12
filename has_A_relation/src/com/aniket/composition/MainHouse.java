package com.aniket.composition;

public class MainHouse {

	public static void main(String[] args) 
	{
		String name = IO.readln("Enter House Name : ");
		
		House house = new House(name);
		
		IO.println(house);
	}

}

package com.aniket.composition;

public class Room 
{
	private int door;
	private int window;
	
	public Room(int door, int window) 
	{
		super();
		this.door = door;
		this.window = window;
	}

	@Override
	public String toString() 
	{
		return "Room [door=" + door + ", window=" + window + "]";
	}	
}

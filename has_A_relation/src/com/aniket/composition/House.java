package com.aniket.composition;

public class House 
{
	private String name;
	private Room room;
	
	public House(String name)
	{
		super();
		this.name = name;
		
		int door = Integer.parseInt(IO.readln("Enter total doors :"));
		int window = Integer.parseInt(IO.readln("Enter total windows :"));
		
		room = new Room(door, window);		
	}

	@Override
	public String toString() {
		return "House [name=" + name + ", room=" + room + "]";
	}	
}

package com.aniket.composition;

public class Classroom 
{
	private int roomNumber;
	private int capacity;
	private int floor;
	private char section;
	
	public Classroom(int roomNumber, int capacity, int floor, char section) 
	{
		super();
		this.roomNumber = roomNumber;
		this.capacity = capacity;
		this.floor = floor;
		this.section = section;
	}

	@Override
	public String toString() 
	{
		return "Classroom [roomNumber=" + roomNumber + ", capacity=" + capacity + ", floor=" + floor + ", section="
				+ section + "]";
	}	
}

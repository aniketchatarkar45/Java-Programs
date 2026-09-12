package com.aniket.aggregation;

public class Collage 
{
	private String clgName;
	private int streamDuration;
	private String address;
	
	private Student student;
	
	public Collage(String clgName, int streamDuration, String address, Student stud)
	{
		this.clgName = clgName;
		this.streamDuration = streamDuration;
		this.address = address;
		
		this.student = stud;
	}
	
	public void displayClgDetails()
	{
		student.showStudentDetails();
		
		IO.println("Collage Name = "+this.clgName);
		IO.println("Stream Duration = "+this.streamDuration);
		IO.println("Collage Address = "+this.address);
	}
}

package com.aniket.aggregation;

public class Student
{
	private int stdRole;
	private String stdName;
	private String stream;
	
	public Student(int stdRole, String stdName, String stream) 
	{
		super();
		this.stdRole = stdRole;
		this.stdName = stdName;
		this.stream = stream;
	}

	public void showStudentDetails()
	{
		IO.println("Student Roll = "+this.stdRole);
		IO.println("Student Name = "+this.stdName);
		IO.println("Stream choosen = "+this.stream);
	}
}

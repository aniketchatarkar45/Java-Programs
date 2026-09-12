package com.aniket.composition;

public class MainSchool 
{
	public static void main(String[] args) 
	{
		String schoolName = IO.readln("Enter School Name : ");
		String schoolCode = IO.readln("Enter School Code : ");
		String schoolAddress = IO.readln("Enter School Address : ");
		int totalStudents = Integer.parseInt(IO.readln("Enter total Student Count : "));
		
		
		School school = new School(schoolName, schoolCode, schoolAddress, totalStudents);
		IO.println(school);
	}

}

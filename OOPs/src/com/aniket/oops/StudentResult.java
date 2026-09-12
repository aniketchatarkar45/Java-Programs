package com.aniket.oops;

public class StudentResult 
{
	int studentId;
	String studentName;
	double marks;
	char grade;
	
	public void setData()
	{
		studentName = IO.readln("Enter your name : ");
		studentId = Integer.parseInt(IO.readln("Enter your ID : "));
		marks = Double.parseDouble(IO.readln("Enter your marks : "));
	}
	
	public void calculateGrade()
	{
		if(marks <= 0)
		{
			IO.println("Invalid marks");
			System.exit(0);
		}
		if(marks >= 90)
		{
			grade = 'A';
		}
		else if(marks >= 75)
		{
			grade = 'B';
		}
		else if(marks >= 60)
		{
			grade = 'C';
		}
		else
		{
			grade = 'F';
		}
	}
	
	public void displayResult()
	{
		IO.println("Student Name : "+studentName);
		IO.println("Student Id   : "+studentId);
		IO.println("Student Marks: "+marks);
		
		if(grade == 'A' || grade == 'B' || grade == 'C')
		{
			IO.println(studentName+" Congrats.. Your status is PASS and your grade is "+grade);
		}
		else
		{
			IO.println(studentName+" Your status is FAIL");
		}
	}
	
	public void main() 
	{
		StudentResult s1 = new StudentResult();
		
		s1.setData();
		s1.calculateGrade();
		s1.displayResult();
	}
}

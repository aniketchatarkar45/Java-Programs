package com.aniket.method_overloading_object_passing;

public class StudentGradeCalculator 
{
	public static void main(String []args)
	{
		String name = IO.readln("Enter Student Name : ");
		int marks = Integer.parseInt(IO.readln("Enter your marks : "));
		
		Student stud = new Student(name, marks);
		
		StudentGrade studGrade = CalculateStudentGrade.calculateGrade(stud);
		
		IO.println(studGrade);
	}
}

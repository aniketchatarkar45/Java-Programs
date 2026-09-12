package com.aniket.method_overloading_object_passing;

public class CalculateStudentGrade 
{
	public static StudentGrade calculateGrade(Student s1)
	{
		int marks = s1.getMarks();
		StudentGrade stdGrade = null;
				
		if(marks > 90)
		{
			 stdGrade = new StudentGrade(s1, 'A');
		}
		else if(marks >= 75)
		{
			stdGrade = new StudentGrade(s1, 'B');
		}
		else if(marks >= 60)
		{
			stdGrade = new StudentGrade(s1, 'C');
		}
		else
		{
			stdGrade = new StudentGrade(s1, 'D');
		}
		
		return stdGrade;
	}
}

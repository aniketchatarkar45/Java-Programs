package com.aniket.reference_type;

record Student(int id, String name, double marks)
{
	
}

public class StudentArrayDemo 
{
	public static void main(String[] args) 
	{
		Student[] students = new Student[3];
		
		students[0] = new Student(101, "Ravi", 89.5);
		students[1] = new Student(102, "Anita", 92.0);
		students[2] = new Student(103, "Kiran", 85.75);
		
		for(Student student : students)
		{
			IO.println(student);
		}
	}
}

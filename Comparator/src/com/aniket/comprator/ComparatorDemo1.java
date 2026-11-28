package com.aniket.comprator;

import java.util.Arrays;
import java.util.Comparator;

record Student(String firstName, String lastName)
{
	
}

public class ComparatorDemo1 
{
	public static void main(String[] args) 
	{
		Student []students = new Student[3];
		
		students[0] = new Student("Aniket", "Chatarkar");
		students[1] = new Student("Gokul", "Lade");
		students[2] = new Student("Mukesh", "Kamble");
		
		IO.println("Original Student Data:");
		for(Student student : students)
		{
			IO.println(student);
		}
		
		IO.println();
		
		//Lambda
		Comparator<Student> lastNameComparator = (s1, s2) -> 
		{
			return s1.lastName().compareTo(s2.lastName());
		};
		
		Arrays.sort(students, lastNameComparator);
		
		IO.println("Sorted Student Data based on Last name:");

        for(Student student : students)
        {
            IO.println(student);
        }
	}
}

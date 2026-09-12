package com.aniket.reference_type;

import java.util.Scanner;

record Course(Integer id, String name, double fee)
{
	
}

record Offer(String offerText)
{
	
}

record EducationInstitute(Course[] courses, Offer[] offers)
{
	public void enrollStudentInCourse(int courseId, String studentName)
	{
		boolean isFound = false;
		
		for(Course course : courses)
		{
			if(course.id().equals(courseId))
			{
				IO.println(studentName+" enrolled in "+course.name());
				isFound = true;
				break;
			}
		}
		
		if(!isFound)
		{
			IO.println("Course with ID "+courseId+" not found.");
		}
	}
}

record Student1(String name, EducationInstitute institute)
{
	public void viewCoursesAndFees()
	{
		Course [] courses = institute.courses();
		
		IO.println("\nAvailable Cources are: ");
		
		for(Course course : courses)
		{
			IO.println(course);
		}
	}
	
	public void viewOffers()
	{
		Offer[] offers = institute.offers();
		
		IO.println("\nAvailable Offers are: ");
		
		for(Offer offer : offers)
		{
			IO.println(offer);
		}
	}
	
	public void enrollInCourse(int courseId, String stdname)
	{
		institute.enrollStudentInCourse(courseId, stdname);
	}
}

public class StudentEnrollmentProcess 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.print("Enter the student name:");
		String studentName = sc.nextLine();
		
		Course[] courses = new Course[3];
		
		courses[0] = new Course(1, "Java", 35000.85);
		courses[1] = new Course(2, ".Net", 33000.53);
		courses[2] = new Course(3, "Python", 28000.54);	
		
		
		Offer[] offers = new Offer[2];
		offers[0] = new Offer("Special discount: Get 20% off on all courses!");
		offers[1] = new Offer("Limited time offer: Enroll in any two courses and get one course free!");
		
		
		EducationInstitute institute = new EducationInstitute(courses, offers);
		
		Student1 student = new Student1(studentName, institute);
		
		student.viewCoursesAndFees();
		student.viewOffers();
		

		IO.print("\nEnter the course Id:");
		int cid = sc.nextInt();
		
		student.enrollInCourse(cid, studentName);	
		
		sc.close();
	}
}

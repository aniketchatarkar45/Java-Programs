package a_com.Vector_class;

import java.util.Vector;

//Updating the Student marks and sort based on the id

record Student(Integer id, String name, Double marks)
{
	
}

public class SortingDataBasedOnId 
{
	public static void main(String[] args) 
	{
		Student s1 = new Student(101, "Rohit", 76D);
		Student s2 = new Student(104, "Ram", 90D);
		Student s3 = new Student(103, "Virat", 56D);
		Student s4 = new Student(105, "Prabhas", 88D);
		Student s5 = new Student(102, "Rani", 55D);
		
		Vector<Student> listOfStudents = new Vector<>();
		
		listOfStudents.add(s1);
		listOfStudents.add(s2);
		listOfStudents.add(s3);
		listOfStudents.add(s4);
		listOfStudents.add(s5);	
		
		IO.println("Before Updation of the Marks : ");
		listOfStudents.forEach(IO::println);
		
		Integer id = Integer.valueOf(IO.readln("Enter the Student id to update the marks :"));
		Double marks = Double.valueOf(IO.readln("Enter the updated marks :"));
		
		for(int i=0; i<listOfStudents.size(); i++)
		{
			if(listOfStudents.get(i).id().equals(id))
			{
				listOfStudents.set(i, new Student(listOfStudents.get(i).id(), listOfStudents.get(i).name(), marks));
			}
		}
		
		IO.println("\nAfter Updation of the Marks : ");
		listOfStudents.forEach(IO::println);
		
		IO.println("\nSort the Object based on the Marks : ");
		listOfStudents.sort((stud1, stud2) -> Double.compare(stud2.marks(), stud1.marks()));
		listOfStudents.forEach(IO::println);
	}
}

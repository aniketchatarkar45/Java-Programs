package e_com.TreeSet_class;

import java.util.TreeSet;

record Student(Integer id, String name)
{
	
}

public class Sort_using_Comparator {

	public static void main(String[] args) 
	{		
		TreeSet<Student> students = new TreeSet<>((s1, s2) -> Integer.compare(s1.id(), s2.id()));
		
		students.add(new Student(222, "Raj"));
		students.add(new Student(111, "Zuber"));
		students.add(new Student(333, "Aryan"));
		
		students.forEach(std -> IO.println(std));
	}
}

package com.aniket.predicate;

import java.util.function.Predicate;

//Using Class
//class Student
//{
//	private int id;
//	private String name;
//	private int marks;
//	
//	public Student(int id, String name, int marks)
//	{
//		this.id = id;
//		this.name = name;
//		this.marks = marks;
//	}
//	
//	public int getId() {
//		return id;
//	}
//
//	public void setId(int id) {
//		this.id = id;
//	}
//
//	public String getName() {
//		return name;
//	}
//
//
//
//
//	public void setName(String name) {
//		this.name = name;
//	}
//
//	public int getMarks() {
//		return marks;
//	}
//
//	public void setMarks(int marks) {
//		this.marks = marks;
//	}
//
//	@Override
//	public String toString() {
//		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
//	}	
//}

//Using Record
record Student(int id, String name, int marks)
{
	
}

public class PredicateDemo4 {

	public static void main(String[] args)
	{
		Predicate<Student> p4 = (stud) -> stud.marks() >= 50;
		
		Student s1 = new Student(101, "Aniket", 89);
		
		boolean isPass = p4.test(s1);
		
		IO.println("Is "+s1.name()+" pass in exam? :"+isPass);
	}

}

package com.aniket.method_overloading_object_passing;

public class StudentGrade 
{
	private Student student;
	private char stdGrade;
	
	
	public StudentGrade(Student student, char studentGrade) 
	{
		this.student = student;
		this.stdGrade = studentGrade;
	}

	//Getters & Setters
	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public char getStudentGrade() {
		return stdGrade;
	}

	public void setStudentGrade(char studentGrade) {
		this.stdGrade = studentGrade;
	}

	public String toString() {
		//[The Student Raj has 'A' Grade]
		return "[The Student '"+student.getName()+"' has '"+this.stdGrade+"' Grade"+"]";
	}
}

package com.aniket.deepCopy;

public class StudentDemo 
{
	public static void main(String []args)
	{
		String name = IO.readln("Enter Student Name : ");
		int roll = Integer.parseInt(IO.readln("Enter Student RollNumber : "));
		String course = IO.readln("Enter Student Course Name : ");
		double marks = Double.parseDouble(IO.readln("Enter Student Marks : "));
		
		Student stud = new Student(roll, name, course, marks);
		
		//Deep Copy
		Graduate graduate = new Graduate(stud);
		
		//Printing the details via Getters.
		IO.println("\nStudent Details:");
		IO.println("Name : "+stud.getStudentName());
		IO.println("Roll Number : "+stud.getStudentRoll());
		IO.println("Course : "+stud.getCourse());
		IO.println("Marks : "+stud.getStudentMarks());
		
		double graceMarks = Double.parseDouble(IO.readln("\nEnter Grace Marks : "));
		
		//Updating marks via Setter.
		graduate.addGraceMarks(graceMarks);
		
		//Printing the details via Getters.
		IO.println("\nGraduate Details:");
		IO.println("Name : "+graduate.getGraduateName());
		IO.println("Roll Number : "+graduate.getGraduateRoll());
		IO.println("Course : "+graduate.getGraduateCourse());
		IO.println("Marks : "+graduate.getGraduateMarks());
	}
}

class Student
{
	private int studentRoll;
	private String studentName;
	private String course;
	private double studentMarks;
	
	public Student(int studentRoll, String studentName, String course, double studentMarks) 
	{
		if(studentMarks > 100 || studentMarks < 0)
		{
			System.err.println("Invalid Marks");
			System.exit(0);
		}
		
		if(studentRoll <= 0)
		{
			System.err.println("Invalid Roll Number");
			System.exit(0);
		}
		
		if(studentName.equals("null") || studentName.isBlank() || studentName.equals(" "));
		{
			System.err.println("Invalid Student Name : No student found with name "+studentName+".");
			System.exit(0);
		}
		
		if(course.equals("") || course.isBlank() || course.equals("null"))
		{
			System.err.println("Invalid Course Name : No course found with name "+course+".");
			System.exit(0);
		}
		
		this.studentName = studentName;
		this.studentRoll = studentRoll;
		this.course = course;
		this.studentMarks = studentMarks;
	}

	public int getStudentRoll() {
		return studentRoll;
	}

	public String getStudentName() {
		return studentName;
	}
	
	public String getCourse() {
		return course;
	}

	public double getStudentMarks() {
		return studentMarks;
	}	
}

class Graduate
{
	private int graduateRoll;
	private String graduateName;
	private String graduateCourse;
	private double graduateMarks;
	
	public Graduate(Student s1)
	{
		this.graduateRoll = s1.getStudentRoll();
		this.graduateName = s1.getStudentName();
		this.graduateCourse = s1.getCourse();
		this.graduateMarks = s1.getStudentMarks();
	}

	public double getGraduateMarks() {
		return graduateMarks;
	}

	public void addGraceMarks(double graceMarks) {
		if(graceMarks > 5 || graceMarks < 0)
		{
			System.err.println("Invalid Grace Marks");
			System.exit(0);
		}
		this.graduateMarks = graduateMarks + graceMarks;
	}

	public int getGraduateRoll() {
		return graduateRoll;
	}

	public String getGraduateName() {
		return graduateName;
	}

	public String getGraduateCourse() {
		return graduateCourse;
	}	
}

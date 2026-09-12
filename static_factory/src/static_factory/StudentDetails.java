package static_factory;

public class StudentDetails 
{
	public static void main(String []args)
	{
		while(true)
		{
			String name = IO.readln("Enter Student Name : ");
			int age = Integer.parseInt(IO.readln("Enter Student Age : "));
			String grade = IO.readln("Enter Student Grade : ");
			
			Student stud = Student.createStudentObject(name, age, grade);
			
			IO.println(stud);
			
			String choice = IO.readln("you want to continue : ");
			
			if(choice.equalsIgnoreCase("No"))
			{
				System.err.println("Okay, Thanks for your confirmation..!!");
				System.exit(0);
			}
		}
	}
}

class Student
{
	//Data Hiding
	private String name;
	private int age;
	private String grade;
	
	private Student(String name, int age, String grade) 
	{
		//Variable Shadowing
		this.name = name;
		this.age = age;
		this.grade = grade;
	}
	
	//Factory Method
	public static Student createStudentObject(String name, int age, String grade)
	{
		Student stud = new Student(name, age, grade);
		return stud;
	}

	public String toString() 
	{
		return "Student [name=" + name + ", age=" + age + ", grade=" + grade + "]";
	}
}
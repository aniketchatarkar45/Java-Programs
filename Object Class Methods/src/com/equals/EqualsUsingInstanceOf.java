package com.equals;

class Student2
{
	private int studentId;
	private String studentName;
	
	public Student2(int studentId, String studentName)
	{
		super();
		this.studentId = studentId; 
		this.studentName = studentName;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		if(obj instanceof Student2)
		{
			Student2 s2 = (Student2) obj;
			if(this.studentId == s2.studentId && this.studentName.equals(s2.studentName))
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		else
		{
			System.err.println("Comparison is not possible");
		}
		
		return false;
	}
		
}


class Manager{
	private int managerId; 
	private String managerName;
	
	public Manager(int managerId, String managerName)
	{
		this.managerId = managerId;
		this.managerName =managerName;
	}
}

public class EqualsUsingInstanceOf {
	public static void main(String[] args) {
		Student s1 = new Student(222, "Scott");
		Student s2 = new Student(333, "Scott");
		Manager m1 = new Manager(222, "Scott");
		System.out.println(s1.equals(m1));
	}
}

package com.aniket.oops;

public class MainForStudent {
	void main()
	{
		Student raj = new Student();
		raj.name = "Aniket";
		raj.id = 101;
		raj.height = 5.9;
		
		raj.talk();
		raj.writeExam();
		raj.walk();
		
		IO.println("---------------------------------------------------------------");
		
		Student	priya = new Student();
		priya.name = "Priya";
		priya.id = 102;
		priya.height = 5.5;
		
		priya.talk();
		priya.writeExam();
		priya.walk();
	}
}

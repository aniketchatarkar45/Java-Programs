package com.aniket.composition;

public class School 
{
	private String school;
	private String schoolCode;
	private String address;
	private int totalStudents;
	private Classroom classroom;
	private Principal principal;
	
	public School(String school, String schoolCode, String address, int totalStudents) 
	{
		super();
		this.school = school;
		this.schoolCode = schoolCode;
		this.address = address;
		this.totalStudents = totalStudents;
		
		
		//Classroom data.
		int roomNum = Integer.parseInt(IO.readln("Enter classroom Number : "));
		int capacity = Integer.parseInt(IO.readln("Enter classroom Capacity : "));
		int floor = Integer.parseInt(IO.readln("Enter Floor Number : "));
		char section = IO.readln("Enter a Section : ").charAt(0);
		
		classroom = new Classroom(roomNum, capacity, floor, section);
		
		
		//Principal Data.
		String name = IO.readln("Enter Principal Name : ");
		String id = IO.readln("Enter Principal Id : ");
		int expt = Integer.parseInt(IO.readln("Enter Principal Experience : "));
		String qualification = IO.readln(IO.readln("Enter Principal Qualification : "));
		
		principal = new Principal(name, id, expt, qualification);
	}

	@Override
	public String toString() {
		return "School [school=" + school + ", schoolCode=" + schoolCode + ", address=" + address + ", totalStudents="
				+ totalStudents + ", classroom=" + classroom + ", principal=" + principal + "]";
	}	
}

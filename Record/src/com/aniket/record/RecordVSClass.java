package com.aniket.record;

public class RecordVSClass {

	public static void main(String[] args)
	{
		EmployeeClass emp1 = new EmployeeClass(101, "aniket");
		
		EmployeeClass emp2 = new EmployeeClass(101, "aniket");
		
		IO.println(emp1);
		IO.println(emp1.hashCode()+" : "+emp2.hashCode());
		IO.println(emp1.equals(emp2));
		
		
		IO.println("----------------------------------------------");
		
		EmployeeRecord rec1 = new EmployeeRecord(102, "Gokul");
		EmployeeRecord rec2 = new EmployeeRecord(102, "Gokul");
		
		IO.println(rec1);
		IO.println(rec1.hashCode()+" : "+rec2.hashCode());
		IO.println(rec1.equals(rec2));
		
		IO.println("----------------------------------------------");
		
		//We can write inner class inside Record
		RecordOuter recOut = new RecordOuter("Sopan", 104);
		IO.println(recOut);
		
		RecordOuter.Inner in = recOut.new Inner("Hyderabad");
		IO.println(in);		
	}

}

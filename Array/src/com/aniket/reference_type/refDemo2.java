package com.aniket.reference_type;

//import java.util.Arrays;

record Employee(Integer id, String name, double salary)
{
	
}

public class refDemo2 {

	public static void main(String[] args) 
	{
		Employee [] employees = new Employee[3];
		
		employees[0] = new Employee(101, "Aniket", 90454.3);
		employees[1] = new Employee(102, "Pavan", 80454.9);
		employees[2] = new Employee(103, "Gokul", 91454.6);
		
		for(Employee emp : employees) {
			IO.println(emp);
		}
		
//		int noOfEmp = Integer.parseInt(IO.readln("Enter NoOfEmployees: "));
//		
//		Employee []employees = new Employee[noOfEmp];
//		
//		for(int i=0; i<noOfEmp; i++) {
//			IO.println("Enter Employee "+(i+1)+" details.");
//			int id = Integer.parseInt(IO.readln("Enter Emp ID: "));
//			String name = IO.readln("Enter Emp Name: ");
//			double salary = Double.parseDouble(IO.readln("Enter Emp Salary: "));
//			
//			employees[i] = new Employee(id, name, salary);
//		}
//		
//		IO.println(Arrays.toString(employees));
		
		
		
		
	
	}
}

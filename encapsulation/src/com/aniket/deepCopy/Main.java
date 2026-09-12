package com.aniket.deepCopy;

public class Main 
{
	public static void main(String[] args) 
	{
		String name = IO.readln("Enter Employee Name: ");
		int id = Integer.parseInt(IO.readln("Enter Employee Id: "));
		double salary = Double.parseDouble(IO.readln("Enter Employee Salary: "));
		
		Employee emp = new Employee(name, id, salary);
		
		Manager man = new Manager(emp);
		 
		double updatedSal = Double.parseDouble(IO.readln("Enter New Salary: "));
		
		man.setManagerSalary(updatedSal);
		
		IO.println("Salary before become a Manager : "+emp.getEmployeeSalary());
		
		IO.println("Name : "+man.getManagerName());
		IO.println("ID : "+man.getManagerId());
		IO.println("Salary after become a Manager : "+man.getManagerSalary());
	}

}

package c_com.ArrayList_class;

import java.util.ArrayList;
import java.util.Scanner;

record Employee5(String name, String position, Double salary)
{


}

class Directory 
{
	ArrayList<Employee5> employees = new ArrayList<>();
	
	//Add
	public void addEmployee(Employee5 emp)
	{
		employees.add(emp);
		IO.println(emp.name()+" is added Successfully!!");
	}
	
	//Retrieve
	public void displayAllEmployees()
	{
		IO.println("*** Employee Data ***");
		employees.forEach(IO::println);
	}
	
	//Update
	public void updateEmployee(Integer index, String newPosition, Double newSalary)
	{
		for(int i=0; i<employees.size(); i++)
		{			
			if(i == index)
			{
				System.out.println("hi");
				employees.set(i, new Employee5(employees.get(i).name(), newPosition, newSalary));
				IO.println(employees.get(i).name()+" employee data is Updated!!");
			}
			else
			{
				IO.println(index+" position employee is NOT available!!");
			}
		}
	}
	
	//Delete
	public void deleteEmployee(String name)
	{
//		employees.removeIf(emp-> emp.name().equalsIgnoreCase(name));
		
		
		for(int i=0; i<employees.size(); i++)
		{
			if(employees.get(i).name().equals(name))
			{
				employees.remove(employees.get(i));
				IO.println(name+" employee data is deleted!!");
				break;
			}
			else
			{
				IO.println(name+" employee NOT available to Delete!!");
			}
		}
	}
}

public class EmployeeDirectoryExample 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		Directory dr = new Directory();
		
		IO.println("*** Menu ***");
		IO.println("1. Add Employee.");
		IO.println("2. Display All Employee.");
		IO.println("3. Update Employee.");
		IO.println("4. Delete Employee.");
		IO.println("5. Exit.");
		
		while(true)
		{
			IO.println("\nEnter your choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
				case 1 -> 
				{
					IO.println("Enter Employee Name : ");
					String name = sc.nextLine();
					
					IO.println("Enter Employee Position : ");
					String pos = sc.nextLine();
					
					IO.println("Enter Employee Salary : ");
					Double salary = Double.valueOf(sc.nextLine());
					
					dr.addEmployee(new Employee5(name, pos, salary));					
				}
				case 2 ->
				{
					dr.displayAllEmployees();
				}
				case 3 ->
				{
					IO.println("Enter Index Position to Update Employee : ");
					Integer indexPos = Integer.valueOf(sc.nextLine());
					
					IO.println("Enter New Employee Position : ");
					String newPos = sc.nextLine();
					
					IO.println("Enter New Employee Salary : ");
					Double newSalary = Double.valueOf(sc.nextLine());
					
					
					dr.updateEmployee(indexPos, newPos, newSalary);
				}
				case 4 ->
				{
					IO.println("Enter Name to Delete Employee :");
					String name = sc.nextLine();
					
					dr.deleteEmployee(name);
				}
				case 5 ->
				{
					IO.println("Thannk You!!");
					System.exit(0);
				}
				default -> IO.println("Invalid Choice");
			}
		}		
	}
}

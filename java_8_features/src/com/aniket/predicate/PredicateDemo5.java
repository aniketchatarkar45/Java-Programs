package com.aniket.predicate;

import java.util.function.Predicate;

record Employee(int empId, String empName, double salary)
{
	
}

public class PredicateDemo5 
{
	public static void main(String[] args) 
	{
		Predicate<Employee> p5 = (emp) -> emp.salary() >= 50000;
		
		Employee[] employees = new Employee[5];
		
		employees[0] = new Employee(101, "Mukesh", 30000);
		employees[1] = new Employee(102, "Dinesh", 40000);
		employees[2] = new Employee(103, "Paresh", 56000);
		employees[3] = new Employee(104, "Naresh", 75000);
		employees[4] = new Employee(105, "Rakesh", 20000);
		
		for(Employee employee : employees)
		{
			boolean isSalaryMoreThan50K = p5.test(employee);
			
			if(isSalaryMoreThan50K)
			{
				IO.println(employee.empName()+" is a Manager");
			}
			else
			{
				IO.println(employee.empName()+" is a Barber");
			}
		}
	}

}

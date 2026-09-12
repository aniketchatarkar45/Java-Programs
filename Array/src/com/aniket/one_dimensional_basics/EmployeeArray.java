package com.aniket.one_dimensional_basics;

import java.util.*;

record Employee(int id, String name, double salary)
{

}

public class EmployeeArray
{
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);

        IO.print("Enter no of employee: ");
        int noOfEmp = sc.nextInt();

        Employee[] employees = new Employee[noOfEmp];

        for(int i=0; i<employees.length; i++)
        {
        		IO.print("Enter the id: ");
            int id = sc.nextInt();
            sc.nextLine();

            IO.print("Enter the name: ");
            String name = sc.nextLine();

            IO.print("Enter the salary: ");
            double salary = sc.nextDouble();

            employees[i] = new Employee(id, name, salary);
        }
        
        IO.print("\nEnter the Threshold: ");
        int salaryThreshold = sc.nextInt();
        
        
        
        for(Employee emp : employees)
        {
        		if(emp.salary() > salaryThreshold)
        		{
        			IO.println(emp);
        		}
        }
        
        sc.close();
    }
}

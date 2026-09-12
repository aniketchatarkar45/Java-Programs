package com.aniket.comprator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

record Customer(int id, String name, double bill)
{
	
}

public class CustomerComparator 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.print("Enter number of customers: ");
		int size = sc.nextInt();
		
		Customer[] customers = new Customer[size];
		
		for(int i=0; i<customers.length; i++)
		{
			IO.println();
			
			IO.println("Enter details for Customer "+(i+1)+": ");
			
			IO.print("Customer ID: ");
			int id = sc.nextInt();
			
			sc.nextLine();
			
			IO.print("Customer Name: ");
			String name = sc.nextLine();
			
			IO.print("Customer Bill: ");
			double price = sc.nextDouble();
			
			customers[i] = new Customer(id, name, price);
		}
		
		IO.println("\nOriginal Data:");
		for(Customer cust : customers)
		{
			IO.println(cust);
		}
		
		IO.println("\nSorted data By using Customer Id: ");
		
		//Anonymous Inner Class
		Comparator<Customer> comparatorId = new Comparator<Customer>() 
		{
			@Override
			public int compare(Customer c1, Customer c2) 
			{
				return c1.id() - c2.id();
				//return Integer.compare(c1.id(), c1.id());
			}
		};
		
		Arrays.sort(customers, comparatorId);
		
		for(Customer cust : customers)
		{
			IO.println(cust);
		}
		
		
		IO.println("\nSorted data By using Customer Name: ");
		
		//Lambda
		Comparator<Customer> comparatorName = (cust1, cust2) -> cust1.name().compareTo(cust2.name());
		
		Arrays.sort(customers, comparatorName);
		
		for(Customer cust1 : customers)
		{
			IO.println(cust1);
		}
		
		IO.println("\nSorted data By using Customer Bill: ");
		
		//Direct passing Lambda in to sort method
		Arrays.sort(customers, (a, b) -> Double.compare(a.bill(), b.bill()));
		
		for(Customer cust1 : customers)
		{
			IO.println(cust1);
		}
		
		sc.close();
		
	}
}

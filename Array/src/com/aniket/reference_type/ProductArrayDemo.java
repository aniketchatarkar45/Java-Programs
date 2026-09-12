package com.aniket.reference_type;

import java.util.Scanner;

class Product1
{
	private int id;
	private String name;
	private double salary;
	
	public Product1(int id, String name, double salary)
	{
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}


	@Override
	public String toString() 
	{
		return "Product1 [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
}

public class ProductArrayDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.print("Enter number of products: ");
		int size = sc.nextInt();
		
		Product1[] products = new Product1[size];
		
		for(int i=0; i<products.length; i++)
		{
			IO.println();
			
			IO.println("Enter details for Product "+(i+1)+": ");
			
			IO.print("Product ID: ");
			int id = sc.nextInt();
			
			sc.nextLine();
			
			IO.print("Product Name: ");
			String name = sc.nextLine();
			
			IO.print("Product Price: ");
			double price = sc.nextDouble();
			
			products[i] = new Product1(id, name, price);
		}
		
		IO.println("\nEnter Product ID to search: ");
		Integer searchId = sc.nextInt();
		
		boolean isFound = false;
		
		for(Product1 product : products)
		{
			if(searchId == product.getId())
			{
				System.out.println("\nProduct Found: " + product);
				isFound = true;
				break;
			}			
		}
		
		if(!isFound)
		{
			IO.println("\nProduct with ID "+searchId+" not found.");
		}
		
		sc.close();
	}
}

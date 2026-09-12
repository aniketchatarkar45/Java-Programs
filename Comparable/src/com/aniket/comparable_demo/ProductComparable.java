package com.aniket.comparable_demo;

import java.util.Arrays;
import java.util.Scanner;

record Product(int id, String name, double price) implements Comparable<Product>
{
	@Override
	public int compareTo(Product p2) 
	{
		return this.id() - p2.id();	
	}
}

public class ProductComparable
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.print("Enter number of products: ");
		int size = sc.nextInt();
		
		Product[] products = new Product[size];
		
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
			
			products[i] = new Product(id, name, price);
		}
		
		IO.println("\nOriginal Data:");
		for(Product prod : products)
		{
			IO.println(prod);
		}	
		
		Arrays.sort(products);
		
		IO.println("\nSorted By using Product ID:");
		for(Product prod : products)
		{
			IO.println(prod);
		}
		
		sc.close();
	}
}

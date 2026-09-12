package com.aniket.encapsulation;

import java.util.*;

public class MainInventory 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.print("Enter a Item Name : ");
		String itemName = sc.nextLine(); 
		
		IO.print("Enter price per unit : ");
		double pricePerUnit = sc.nextDouble();
		
		IO.print("Enter quantity in Stock : ");
		int quantity = sc.nextInt(); 
		sc.nextLine();
		
		Inventory item = new Inventory(itemName, pricePerUnit, quantity);
		IO.println("\nInventory Item Details:");
		
		IO.println("Item Name: "+item.getItemName());
		IO.println("Price Per Item: "+item.getPricePerUnit());
		IO.println("Quantity in Stock: "+item.getQuantityInStock());
		IO.println("Total Inventory Value: "+item.calculateTotalvalue());
		
		IO.print("\nAny updation in Stock Price OR Quantity [yes/no]: ");
		String youWantUpdation = sc.nextLine();		
		
		
		if(youWantUpdation.equalsIgnoreCase("No"))
		{
			System.err.println("Okay, Thanks for your Confirmation..!");
			System.exit(0);
		}
		else if(youWantUpdation.equalsIgnoreCase("Yes"))
		{
			System.out.print("\nEnter New Price Per Unit : ");
			double newPrice = sc.nextDouble();
			item.setPricePerUnit(newPrice);
			
			System.out.print("Enter New Quantity in Stock: ");
			int newQty = sc.nextInt();
			item.setQuantityInStock(newQty);
			IO.println("\nUpdated Inventory Item Details:");
			
			IO.println("Item Name: "+item.getItemName());
			IO.println("Price Per Item: "+item.getPricePerUnit());
			IO.println("Quantity in Stock: "+item.getQuantityInStock());
			IO.println("Total Inventory Value: "+item.calculateTotalvalue());
		}
		else
		{
			System.err.println("Invalid");
		}
			
		sc.close();	
	}
}

package com.bank.admin;

import java.util.Scanner;

public class AdminDashboard 
{
	public void operations()
	{
		Scanner sc = new Scanner(System.in);
		
		IO.println("Enter your choice (1-9) : ");
		
		int choice = Integer.parseInt(sc.nextLine());
		
		switch(choice)
		{
			case 1 ->
			{
				
			}
			case 2 ->
			{
				
			}
			case 3 ->
			{
				
			}
			case 4 ->
			{
				
			}
			case 5 ->
			{
				
			}
			case 6 ->
			{
				
			}
			case 7 ->
			{
				
			}
			case 8 ->
			{
				
			}
			case 9 ->
			{
				
			}
			case 10 ->
			{
				
			}
			default -> System.err.print("Invalid choice!!");
		}
		
		sc.close();
	}
}

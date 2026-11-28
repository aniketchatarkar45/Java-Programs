package com.bank.customer;

import java.util.Scanner;

import com.bank.admin.AdminLogin;

public class SystemOverview 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

		IO.println("1. Customer Registration");
		IO.println("2. Customer Login");
		IO.println("3. Admin Login");
		IO.println("4. Exit");

		IO.println("Enter Your Choice (1 to 4) : ");
		int choice = sc.nextInt();

		switch(choice)
		{
			case 1 ->
			{
				CustomerRegistration register = new CustomerRegistration();

				register.validate();
			}

			case 2 ->
			{
				CustomerLogin login = new CustomerLogin();

				login.loginValidate();
			}

			case 3 ->
			{
				AdminLogin login = new AdminLogin();
				login.login();
			}

			case 4 ->
			{
				IO.println("Thank you");
			}

			default ->
			{
				IO.println("Invalid Choice");
			}
		}
		
		sc.close();
	}
}
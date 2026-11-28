package com.bank.admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.bank.customer.CustomerRegistration;

public class AdminLogin 
{
	CustomerRegistration cr = new CustomerRegistration();
	
	public void login()
	{
		Scanner sc = new Scanner(System.in);
		
		IO.println("Enter Username : ");
		String username = sc.nextLine();
		
		IO.println("Enter Password : ");
		String password = sc.nextLine();
		
		if(username.isBlank())
		{
			throw new IllegalArgumentException("Invalid username");
		}
		
		if(password.isBlank())
		{
			throw new IllegalArgumentException("Invalid password");
		}
		
	
		try
		{
			Connection con = cr.connect();
			
			String sqlQuery ="select ADMIN_ID from admin where ADMIN_ID=? and USERNAME=? and PASSWORD=?";
			
			PreparedStatement pstmt = con.prepareStatement(sqlQuery);
			
			String userId = "AD1001";
			
			pstmt.setString(1, userId);
			pstmt.setString(2, username);
			pstmt.setString(3, password);
			
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next())
			{
				if(rs.getString(1).equals(userId))
				{
					IO.println("Login Success");
					AdminDashboard dashboard = new AdminDashboard();
					dashboard.operations();
				}
			}
			else
			{
				throw new IllegalArgumentException("Admin is not found");
			}
		}
		catch(IllegalArgumentException e)
		{
			IO.println(e.getMessage());
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}

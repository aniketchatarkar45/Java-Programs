package com.bank.customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class CustomerLogin
{
	CustomerRegistration cr = new CustomerRegistration();

	Scanner sc = new Scanner(System.in);

	String sqlQuery2 ="select ACCOUNT_NO, PIN from account where ACCOUNT_NO=? and PIN=?";
	
	public void loginValidate()
	{
		try
		{
			IO.println("Enter Account Number:");
			String acc_no = sc.nextLine();

			IO.println("Enter PIN:");
			String pin = sc.nextLine();

			Connection con = cr.connect();

			PreparedStatement pstmt2 = con.prepareStatement(sqlQuery2);

			pstmt2.setString(1, acc_no);
			pstmt2.setString(2, pin);

			ResultSet rs = pstmt2.executeQuery();

			if(rs.next())
			{
			    String dbAccountNo = rs.getString("ACCOUNT_NO");
			    String dbPin = rs.getString("PIN");

			    if(dbAccountNo.equals(acc_no) && dbPin.equals(pin))
			    {
			        IO.println("Login Successful");

			        CustomerDashboard dashboard = new CustomerDashboard(acc_no, pin);
			        dashboard.performOperations();
			    }
			}
			else
			{
			    IO.println("Invalid Credentials");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
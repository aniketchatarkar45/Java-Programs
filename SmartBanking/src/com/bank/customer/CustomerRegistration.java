package com.bank.customer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class CustomerRegistration
{
	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";

	Scanner sc = new Scanner(System.in);

	String sqlQuery1 = "insert into customer values(?,?,?,?,?,?,?,?)";

	public Connection connect()
	{
		Connection con = null;

		try
		{
			Class.forName(driver);

			con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return con;
	}
	

	public void validate()
	{
		try
		{
			IO.println("Enter Customer Name:");
			String name = sc.nextLine();

			IO.println("Enter Date of Birth:");
			String date = sc.nextLine();

			IO.println("Enter Mobile Number:");
			String mobile = sc.nextLine();

			IO.println("Enter Email:");
			String email = sc.nextLine();

			IO.println("Enter Address:");
			String address = sc.nextLine();

			IO.println("Enter Aadhar Number:");
			String aadhar_no = sc.nextLine();

			IO.println("Enter PAN Number:");
			String pan = sc.nextLine();

			if(mobile.length() != 10)
			{
				throw new IllegalArgumentException("Mobile number must be 10 digit");
			}

			if(aadhar_no.length() != 12)
			{
				throw new IllegalArgumentException("Aadhar number must be 12 digit");
			}

			if(pan.length() != 10)
			{
				throw new IllegalArgumentException("PAN number must be 10 digit");
			}

			String customer_id = "CUST1001";

			Connection con = connect();

			PreparedStatement pstmt = con.prepareStatement(sqlQuery1);

			pstmt.setString(1, customer_id);
			pstmt.setString(2, name);
			pstmt.setString(3, date);
			pstmt.setString(4, mobile);
			pstmt.setString(5, email);
			pstmt.setString(6, address);
			pstmt.setString(7, aadhar_no);
			pstmt.setString(8, pan);

			pstmt.executeUpdate();
			
			con.commit();

			IO.println("Customer Registration Successful");
			IO.println("Customer ID: " + customer_id);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
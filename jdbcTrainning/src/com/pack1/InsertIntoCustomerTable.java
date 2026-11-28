package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class InsertIntoCustomerTable {
	
	private String DBuname = "scott";
	private String DBpwd = "tiger";

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		try(sc)
		{
			System.out.println("Enter Customer Id..!");
			String customer_id = sc.nextLine();

			System.out.println("Enter Customer Name..!");
			String customer_Name = sc.nextLine();
			
			System.out.println("Enter Customer DOB..!");
			String customer_DOB = sc.nextLine();

			System.out.println("Enter Mobile..!");
			String customer_mobile = sc.nextLine();

			System.out.println("Enter Email..!");
			String customer_email = sc.nextLine();

			System.out.println("Enter customer Address..!!");
			String customer_Address = sc.nextLine();

			System.out.println("Enter Aadhar..!");
			String customer_aadhar = sc.nextLine();

			System.out.println("Enter PAN..!!");
			String customer_PAN = sc.nextLine();
			
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:free", "scott", "tiger");
			
			Statement stmt = con.createStatement();
			
			int count = stmt.executeUpdate(
				    "insert into customer(C_ID, C_NAME, C_DOB, MOBILE_NO, C_EMAIL, C_ADDRESS, AADHAR, C_PAN) values('"
				    + customer_id + "', '"
				    + customer_Name + "', TO_DATE('" + customer_DOB + "', 'DD-MON-RR'), '"
				    + customer_mobile + "', '"
				    + customer_email + "', '"
				    + customer_Address + "', '"
				    + customer_aadhar + "', '"
				    + customer_PAN + "')"
				);
			
			if (count > 0) {
				System.out.println("Data Inserted Successfully");
			} else {
				System.out.println("Data not Inserted Try again..");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}

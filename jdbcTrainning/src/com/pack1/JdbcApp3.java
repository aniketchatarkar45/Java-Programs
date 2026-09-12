package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;

import java.util.Scanner;

public class JdbcApp3 
{
	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	private String sqlQuery = "insert into employee values('106', 'Virat', 'Kohli', 5500, 'Del')";
	
	void insertData()
	{
		Scanner sc = new Scanner(System.in);
		
		IO.println("Inserting Employee data into Employee table.\n");
		
		try
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			Statement stmt = con.createStatement();
			
			int rowCount = stmt.executeUpdate(sqlQuery);
			
			if(rowCount > 0)
			{
				IO.println("Database Updated!!\n");
				IO.println("Do you want to see the changes? [Y/N]: ");
				
				char choice = sc.nextLine().charAt(0);
				
				switch(choice)
				{
					case 'Y', 'y' ->
					{
						new JdbcApp2().getEmpData();
					}
					case 'N', 'n' ->
					{
						IO.println("Thanks for your confirmation!!");
						System.exit(0);
					}
				}
			}
			else
			{
				IO.println("There is no change in Database");
			}
		}
		catch(SQLIntegrityConstraintViolationException err)
		{
			System.err.println("Duplicate Employee Id's are NOT allowed");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		sc.close();
	}
	
	public static void main(String []args)
	{
		JdbcApp3 obj = new JdbcApp3();
		obj.insertData();
	}
}

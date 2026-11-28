package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Arrays;
import java.util.Scanner;

//Batch Processing

public class JdbcApp17 
{
	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	
	Scanner sc = new Scanner(System.in);
	
	Connection connect()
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
	
	void meth1()
	{
		IO.println("Implementing Batch Processing\n");
		
		try
		{
			Connection con = connect();
			
			Statement stmt = con.createStatement();
			
			IO.println("How many queries you want to add to the batch :");
			int no_ofQueries = Integer.parseInt(sc.nextLine());
			
			for(int i=1; i<=no_ofQueries; i++)
			{
				IO.println("Enter your "+i+" query : ");
			
				stmt.addBatch(sc.nextLine());
			}
			
			int []arr = stmt.executeBatch();
			
			IO.println("Query added ===> "+Arrays.toString(arr));
			
			stmt.clearBatch();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		JdbcApp17 obj = new JdbcApp17();
		obj.meth1();
	}
}
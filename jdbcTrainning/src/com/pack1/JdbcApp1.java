package com.pack1;

import java.sql.Connection;

import java.sql.DriverManager;

public class JdbcApp1 
{
	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	
	
	void createConnection()
	{
		System.out.println("Connecting java program to database");
		
		try 
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			IO.println("Connection created");
			con.close();
		} 
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args)
	{
		new JdbcApp1().createConnection();
	}
}

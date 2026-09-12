package com.pack1;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;

public class JdbcApp6
{
	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	
	void meth1()
	{
		IO.println("-----TYPES-----");
		IO.println(ResultSet.TYPE_FORWARD_ONLY);
		IO.println(ResultSet.TYPE_SCROLL_INSENSITIVE);
		IO.println(ResultSet.TYPE_SCROLL_SENSITIVE);
		
		IO.println("\n-----MODES-----");
		IO.println(ResultSet.CONCUR_READ_ONLY);
		IO.println(ResultSet.CONCUR_UPDATABLE);
		
		try
		{
			Class.forName(driver);
			
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			
			IO.println("\nConnection created");
			
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		JdbcApp6 obj = new JdbcApp6();
		obj.meth1();
	}

}

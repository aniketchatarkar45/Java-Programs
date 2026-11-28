package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect 
{
    private static Connection con = null;
	
	static 
	{	
		try
		{
			Class.forName(DBInfro.driver);
			con = DriverManager.getConnection(DBInfro.DBurl, DBInfro.DBuname, DBInfro.DBpwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static Connection getCon()
	{
		return con;
	}
}

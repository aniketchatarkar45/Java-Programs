package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Vector;

public class JdbcApp14 
{
	private String DBurl, DBuname, DBpwd;
	
	Vector<Connection> v = new Vector<Connection>();
	
	public JdbcApp14(String dBurl, String dBuname, String dBpwd) 
	{
		super();
//		this.driver = driver;
		DBurl = dBurl;
		DBuname = dBuname;
		DBpwd = dBpwd;
	}
	
	void con_Initialization()
	{
		IO.println("Creating '5' Connection objects");
		
		while(v.size() < 5)
		{
			try 
			{
				Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
				v.addElement(con);
			} catch (SQLException e) 
			{
				e.printStackTrace();
			}
			
		}
		for(Object data : v)
		{
			IO.println(data);
		}
		IO.println(v.size()+" "+"Connection Objects present in the Connection Pool");
	}
	
	Connection con_Acquisition()
	{
		IO.println("Assigning a Connection Object");
		Connection con = v.elementAt(0);
		v.remove(con);
		return con;
	}
	
	void con_Return(Connection obj)
	{
		IO.println("Adding the Connection Object back into Connection Pool");
		v.addElement(obj);
		IO.println("-------------------");
		
		for(Object data : v)
		{
			IO.println(data);
		}
	}
}

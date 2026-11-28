package com.pack1;

import java.sql.Connection;

public class ConnectionPool 
{
	String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	String DBuname = "scott";
	String DBpwd = "tiger";
	
	JdbcApp14 obj = new JdbcApp14(DBurl, DBuname, DBpwd);
	
	void meth1()
	{
		IO.println("Implementing Connection pooling");
		
		obj.con_Initialization();
		IO.println("Size of Vector: "+obj.v.size());
		
		
		IO.println("\n----------User 1---------");
		Connection con1 = obj.con_Acquisition();
		IO.println("Size of Vector: "+obj.v.size());
		
		IO.println("\n----------User 2---------");
		Connection con2 = obj.con_Acquisition();
		IO.println("Size of Vector: "+obj.v.size());
		
		IO.println("\n----------User 3---------");
		Connection con3 = obj.con_Acquisition();
		IO.println("Size of Vector: "+obj.v.size());
		
		obj.con_Return(con1);
		obj.con_Return(con2);
		obj.con_Return(con3);
	}
	
	public static void main(String []args)
	{
		ConnectionPool pool = new ConnectionPool();
		pool.meth1();
	}
}

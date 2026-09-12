package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcApp2 
{
	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	private String sqlQuery = "select * from employee";
	
	void getEmpData() 
	{
		IO.println("***** Updated Data *****\n");
	
		try
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sqlQuery);
			
//			int[] arr = new int[10];
//			
//			int i = 1;
			
			while(rs.next())
			{
//				arr[i] = rs.getInt(4);
//				i++;
				
				IO.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
			}
			
//			for(int j=0; j<=i; j++)
//			{
//				for(int k=j+1; k<=i; k++)
//				{
//					if(arr[j] < arr[k])
//					{
//						int temp = arr[j];
//						arr[j] = arr[k];
//						arr[k] = temp;
//					}
//				}
//			}
			
//			for(int element : arr)
//			{
//				IO.println(element);
//			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String []args)
	{
		new JdbcApp2().getEmpData();
	}
}

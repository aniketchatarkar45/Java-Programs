package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcApp4 
{
	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	
	private String deleteQuery = "delete from employee where eid='107'";
	private String updateQuery = "update employee set flname='Singh' where eid='104'";
	private String retriveQuery = "select * from employee where eid='101'";
	
	
	void insertEmpData(String eid, String fname, String lname, int esal, String address)
	{
		String insertQuery = "insert into employee values('"+ eid + "','"+ fname + "','"+ lname + "',"+ esal + ",'"+ address + "')";
		
		try
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			
			Statement stmt = con.createStatement();
			
			int rowCount = stmt.executeUpdate(insertQuery);
			
			if(rowCount > 0)
			{
				IO.println("\nData Inserted!!");
			} else {
				IO.println("There is no change in Database");
			}
			
			stmt.close();
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void deleteEmpData()
	{
		IO.println("\nDeleting the data from Employee Table");
		
		try
		{
			Class.forName(driver);
	
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			Statement  stmt = con.createStatement();
			
			int deleteCount = stmt.executeUpdate(deleteQuery);
			
			if(deleteCount > 0)
			{
				IO.println("Data deleted!!");
			}
			else
			{
				IO.println("There is no change in Database");
			}	
			
			stmt.close(); 
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void updateEmpData()
	{
		IO.println("\nUpdating the data from Employee Table");
		
		try
		{
			Class.forName(driver);
	
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			Statement  stmt = con.createStatement();
			
			int updateCount = stmt.executeUpdate(updateQuery);
			
			if(updateCount > 0)
			{
				IO.println("Data updated!!\n");
			}
			else
			{
				IO.println("There is no change in Database");
			}	
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void retrieveEmpData()
	{
		Scanner sc = new Scanner(System.in);
				
		try
		{
			Class.forName(driver);
	
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			Statement  stmt = con.createStatement();
			
			ResultSet rs = stmt.executeQuery(retriveQuery);
			
			if(rs.next())
			{				
				IO.println("Employee ID : " + rs.getString("EID"));
				IO.println("First Name : " + rs.getString("efname"));
				IO.println("Last Name : " + rs.getString("flname")); 
				IO.println("Salary : " + rs.getInt("esal")); 
				IO.println("Address : " + rs.getString("eaddress"));
				
				IO.println("\nDo you want to continue? (Y/N): ");
				char choice = sc.nextLine().charAt(0);
				
				switch(choice)
				{
					case 'y', 'Y' ->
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
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		sc.close();
	}
	
	
	
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in); 
		
		IO.print("Inseting the data into Employee Table\n");
		
		IO.print("\nEnter a Employee Id: ");
		String eid = sc.nextLine();
		
		IO.print("Enter a Employee first name: ");
		String fname = sc.nextLine();
		
		IO.print("Enter a Employee last name: ");
		String lname = sc.nextLine();
		
		IO.print("Enter the Employee Salary: ");
		int esal = sc.nextInt();
		
		sc.nextLine();
		
		IO.print("Enter a Employee address: ");
		String address = sc.nextLine();
		
		JdbcApp4 object = new JdbcApp4();
		
		object.insertEmpData(eid, fname, lname, esal, address);
		object.deleteEmpData();
		object.updateEmpData();
		object.retrieveEmpData();
		
		sc.close();
	}
}

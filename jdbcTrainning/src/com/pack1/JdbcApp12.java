package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcApp12 {
	
	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	
	private String sqlQuery1 = "select BALANCE from bank_account where ACC_NO=?";
	
	private String sqlQuery2 = "update bank_account set BALANCE = BALANCE-? where ACC_NO=?";
	
	private String sqlQuery3 = "update bank_account set BALANCE = BALANCE+? where ACC_NO=?";
	
	Scanner sc = new Scanner(System.in);
	
	Connection connect()
	{
		Connection con = null;
		
		try
		{
			Class.forName(driver);
			
			con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			
			System.out.println("Connected to DataBase\n");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return con;
	}
	
	
	void payment_status()
	{
		Connection con = connect();
		
		try
		{
			con.setAutoCommit(false);
			
			IO.println("Enter the amount: ");
			int amount = sc.nextInt();
			
			IO.println("Enter the sender acc number:");
			int sender = sc.nextInt();
			
			IO.println("Enter the reciever acc number:");
			int reciever = sc.nextInt();
			
			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery1);
			
			pstmt1.setInt(1, sender);
			
			ResultSet rs1 = pstmt1.executeQuery();
			
			if(rs1.next())
			{
//				IO.println("Sender Acc Balace is: "+rs1.getInt(1));
				
				if(rs1.getInt(1) < amount)
				{
					throw new Exception("Insufficient Balance!!");
				}
					PreparedStatement pstmt2 = con.prepareStatement(sqlQuery2);
					pstmt2.setInt(1, amount);
					pstmt2.setInt(2, sender);
					
					PreparedStatement pstmt3 = con.prepareStatement(sqlQuery3);
					pstmt3.setInt(1, amount);
					pstmt3.setInt(2, reciever);
					
					
					int rowCount1 = pstmt2.executeUpdate();
					int rowCount2 = pstmt3.executeUpdate();
					
					if(rowCount1 == 0)
					{
						throw new Exception("Sender is Not Found");
					}
					
					if(rowCount2 == 0)
					{
						throw new Exception("Receiver Account Not Found");
					}
					
					con.commit();
					
					IO.println("Transaction successful");
				}
				else 
				{ 
					throw new Exception("Sender Account Not Found");
				}
		}
					
		catch(Exception e)
		{
			try 
			{ 
				con.rollback();
			} 
			catch(Exception ex)
			{ 
				ex.printStackTrace(); 
			} 
			
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		new JdbcApp12().payment_status();
	}

}

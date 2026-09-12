package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class JdbcApp11 
{

	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	
	String sqlQuery1 = "update trainseatavailability set available_seats = available_seats-1 where tain_id=? and journey_date=? and class=? and available_seats>0";
	String sqlQuery2 = "insert into bookingdetails values(?, ?, ?, ?, ?)";
	
	String sqlQuery3 = "select payment_status from customerpayment where customer_id=?";
	
	String sqlQuery4 = "update bookingdetails set STATUS='Success' where customer_id=?";
	
	Scanner sc= new Scanner(System.in);
	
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
	
	void meth1()
	{
		IO.println("Implementing Transaction Managements\n");
		
		try
		{
			Connection con = connect();
			
			IO.println("getAutoComit = "+con.getAutoCommit());
			con.setAutoCommit(false);
			IO.println("getAutoComit = "+con.getAutoCommit());
			
			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery1);
			
			pstmt1.setString(1, "12345");
			pstmt1.setString(2, "2024-10-10");
			pstmt1.setString(3, "Sleeper");
	
			int rowCount = pstmt1.executeUpdate();
			
			if(rowCount == 0)
			{
				throw new RuntimeException("\nSeat is NOT available");
			}
			else
			{
				IO.println("\nSeat Locked!!!");
				
				Savepoint sp = con.setSavepoint();
				
				PreparedStatement pstmt2 = con.prepareStatement(sqlQuery2);
				pstmt2.setString(1, "B101");
				pstmt2.setString(2, "12345");
				pstmt2.setString(3, "C123");
				pstmt2.setInt(4, 1);
				pstmt2.setString(5, "Payment pending");
				
				int rowCount2 = pstmt2.executeUpdate();
				
				if(rowCount2 == 0)
				{
					throw new RuntimeException("Illegal Argument!!!");
				}
				else {
					IO.println("Booking record Created");
					IO.println("Waiting for Payment Confirmation");
				}
//
//				
//				PreparedStatement pstmt3 = con.prepareStatement(sqlQuery3);
//				pstmt3.setString(1, "C123");
//				
//				ResultSet rs = pstmt3.executeQuery();
//				
//				if(rs.next())
//				{
//					if(rs.getString(1).equals("Success"))
//					{
//						PreparedStatement pstmt4 = con.prepareStatement(sqlQuery4);
//						pstmt4.setString(1, "C123");
//						
//						int rowCount3 = pstmt4.executeUpdate();
//						
//						if(rowCount3 == 0)
//						{
//							throw new RuntimeException("Transaction Failed!!!");
//						} 
//						else
//						{
//							IO.println("Transaction Successfull!!");
////							con.releaseSavepoint(sp);
//							con.commit();
//						}
//						
//					}
//					else
//					{
//						IO.println("Payment NOT DONE!!");
//						IO.println("Rolling back to the last savepoint");
//						con.rollback(sp);
//					}
//				}
			}			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public static void main(String[] args) 
	{
		new JdbcApp11().meth1();
	}
}

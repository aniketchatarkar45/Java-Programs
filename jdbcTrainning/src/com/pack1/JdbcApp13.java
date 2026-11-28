package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcApp13 {
	String driver = "oracle.jdbc.OracleDriver";
	String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	String DBuname = "scott";
	String DBpwd = "tiger";

	private String sqlQuery1 = "select * from MovieSeatAvailability where movie_name=?";

	private String sqlQuery2 = "insert into MovieBookingDetails values(?,?,?,?,?)";

	private String sqlQuery3 = "update MovieSeatAvailability set available_seats = available_seats - ? where movie_id = ?";
	
	private String sqlQuery4 = "select * from MovieBookingDetails where booking_id=?"; private String sqlQuery5 = "update MovieSeatAvailability " + "set available_seats = available_seats + ? " + "where movie_id=?"; private String sqlQuery6 = "update MovieBookingDetails " + "set status=? " + "where booking_id=?";
	
	Scanner sc = new Scanner(System.in);

	Connection connect() {

		Connection con = null;

		try {
			Class.forName(driver);

			con = DriverManager.getConnection(DBurl, DBuname, DBpwd);

			System.out.println("Connected to DataBase\n");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return con;
	}
	
	
	public void checkTicket() 
	{ 
		Connection con = connect();
		try 
		{ 
			PreparedStatement pstmt = con.prepareStatement(sqlQuery1);
			pstmt.setString(1, "Chhaava");
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
			{ 
				IO.println("Movie Name : " + rs.getString(2));
				IO.println("Available Seats : " + rs.getInt(3));
				IO.println("Total Seats : " + rs.getInt(4));
			} 
			else
			{
				IO.println("Movie Not Found");
			} 
		} 
		catch(Exception e)
		{
			e.printStackTrace();
		} 
	}

	public void bookTicket()
	{ 
		Connection con = connect();
		try
		{
			con.setAutoCommit(false);
			
			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery1);
			pstmt1.setString(1, "Chhaava");
			
			ResultSet rs = pstmt1.executeQuery();
			
			if(!rs.next())
			{ 
				IO.println("Movie Not Found");
				return;
			}
			String movieId = rs.getString(1);
			
			int availableSeats = rs.getInt(3);
			IO.println("Movie Name : " + rs.getString(2));
			IO.println("Available Seats : " + availableSeats);
			IO.println("Enter number of tickets:");
			int ticketCount = sc.nextInt();
			if(ticketCount <= 0)
			{
				IO.println("Invalid ticket count"); 
			} 
			else if(ticketCount > availableSeats)
			{ 
				IO.println("Not enough seats available");
			}
			else
			{ 
				PreparedStatement pstmt2 = con.prepareStatement(sqlQuery3);
				pstmt2.setInt(1, ticketCount);
				pstmt2.setString(2, movieId);
				int rowCount1 = pstmt2.executeUpdate();
				if(rowCount1 > 0)
				{ 
					PreparedStatement pstmt3 = con.prepareStatement(sqlQuery2);
					pstmt3.setString(1, "B1003");
					pstmt3.setString(2, movieId);
					pstmt3.setString(3, "C01");
					pstmt3.setInt(4, ticketCount);
					pstmt3.setString(5, "Pending Payment");
					int rowCount2 = pstmt3.executeUpdate(); 
					if(rowCount2 > 0) 
					{ 
						con.commit();
						IO.println("Movie Ticket Booked");
						IO.println("Tickets Booked : " + ticketCount);
						IO.println("Remaining Seats : " + (availableSeats - ticketCount));
					} 
					else 
					{ 
						con.rollback();
						IO.println("Booking Failed");
					}
				}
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
	
	public void cancelTicket()
	{ 
		Connection con = connect();
		try 
		{ 
			con.setAutoCommit(false);
			
			IO.println("Enter Booking ID:");
			String bookingId = sc.next(); 
			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery4);
			pstmt1.setString(1, bookingId);
			ResultSet rs = pstmt1.executeQuery();
			if(!rs.next()) 
			{ 
				IO.println("Booking Not Found");
				return; 
			} 
			String movieId = rs.getString(2);
			int ticketCount = rs.getInt(4);
			String status = rs.getString(5); 
			if(status.equals("Cancelled"))
			{ 
				IO.println("Ticket is already cancelled");
			}
			else
			{ 
				PreparedStatement pstmt2 = con.prepareStatement(sqlQuery5);
				pstmt2.setInt(1, ticketCount); 
				pstmt2.setString(2, movieId);
				int rowCount1 = pstmt2.executeUpdate();
				if(rowCount1 > 0) 
				{ 
					PreparedStatement pstmt3 = con.prepareStatement(sqlQuery6); 
					pstmt3.setString(1, "Cancelled");
					pstmt3.setString(2, bookingId); 
					int rowCount2 = pstmt3.executeUpdate(); 
					if(rowCount2 > 0)
					{ 
						con.commit();
						IO.println("Ticket Cancelled"); 
						IO.println("Tickets Released : " + ticketCount);
					} 
					else 
					{ 
						con.rollback();
						
						IO.println("Cancellation Failed");
					} 
				} 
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
		JdbcApp13 obj = new JdbcApp13();
		
		IO.println("1. Check Ticket");
		IO.println("2. Book Ticket");
		IO.println("3. Cancel Ticket");
		IO.println("Enter your choice:");
		int choice = obj.sc.nextInt();
		
		switch(choice)
		{ 
			case 1 ->
			{
				obj.checkTicket();
			}
			case 2 ->
			{
				obj.bookTicket();
			}
			case 3 ->
			{
				obj.cancelTicket(); 
			}
			default -> IO.println("Invalid Choice");
			}
		}
	}


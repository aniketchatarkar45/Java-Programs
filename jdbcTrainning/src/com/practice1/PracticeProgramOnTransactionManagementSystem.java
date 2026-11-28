package com.practice1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class PracticeProgramOnTransactionManagementSystem
{
	private Connection con;
	final Scanner sc = new Scanner(System.in);

	private String driver = "oracle.jdbc.OracleDriver";
	private String dburl = "jdbc:oracle:thin:@localhost:1521:free";
	private String username = "scott";
	private String password = "tiger";

	private Savepoint savepoint;

	public PracticeProgramOnTransactionManagementSystem() throws Exception
	{
		Class.forName(driver);

		con = DriverManager.getConnection(dburl, username, password);

		con.setAutoCommit(false);
	}

	// Task 1 : Book a Movie Ticket
	public void bookTicket(String movieId, String customerId, int seatNumber)
	{
		try(sc)
		{
			String query1 = "SELECT AVAILABLE_SEATS FROM MovieSeatAvailability "
					+ "WHERE MOVIE_ID=? FOR UPDATE";

			PreparedStatement ps1 = con.prepareStatement(query1);

			ps1.setString(1, movieId);

			ResultSet rs = ps1.executeQuery();

			if (rs.next())
			{
				int availableSeats = rs.getInt("AVAILABLE_SEATS");
				
				if (availableSeats > 0)
				{
					// Deduct 1 seat
					String query2 = "UPDATE MovieSeatAvailability "
							+ "SET AVAILABLE_SEATS=AVAILABLE_SEATS-1 "
							+ "WHERE MOVIE_ID=?";

					PreparedStatement ps2 = con.prepareStatement(query2);

					ps2.setString(1, movieId);

					ps2.executeUpdate();

					// Savepoint after seat locking
					savepoint = con.setSavepoint("SEAT_LOCK");

					// Insert booking record
					String query3 = "INSERT INTO MovieBookingDetails "
							+ "(BOOKING_ID, MOVIE_ID, CUSTOMER_ID, SEAT_NUMBER, STATUS) "
							+ "VALUES (?, ?, ?, ?, ?)";

					PreparedStatement ps3 = con.prepareStatement(query3);

					String bookingId = "B" + (1000 + seatNumber);

					ps3.setString(1, bookingId);
					ps3.setString(2, movieId);
					ps3.setString(3, customerId);
					ps3.setInt(4, seatNumber);
					ps3.setString(5, "Pending Payment");

					ps3.executeUpdate();

					System.out.println("Ticket booked successfully.");
					System.out.println("Booking ID : " + bookingId);
					System.out.println("Status     : Pending Payment");
				}
				else
				{
					System.out.println("No seats available.");
				}
			}
			else
			{
				System.out.println("Movie ID not found.");
			}
		}
		catch (Exception e)
		{
			try
			{
				con.rollback();

				System.out.println("Transaction rolled back.");
			}
			catch (Exception e1)
			{
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
	}

	// Task 2 : Check Available Seats
	public void checkAvailability(String movieId)
	{
		try
		{
			String query = "SELECT AVAILABLE_SEATS FROM MovieSeatAvailability "
					+ "WHERE MOVIE_ID=?";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, movieId);

			ResultSet rs = ps.executeQuery();

			if (rs.next())
			{
				int availableSeats = rs.getInt("AVAILABLE_SEATS");

				System.out.println("Available Seats : " + availableSeats);
			}
			else
			{
				System.out.println("Movie ID not found.");
			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}

	// Task 3 : Handle Payment Status
	public void handlePayment(String bookingId, String customerId)
	{
		try
		{
			String query1 = "SELECT PAYMENT_STATUS FROM CUSTOMERPAYMENT1 "
					+ "WHERE CUSTOMER_ID=?";

			PreparedStatement ps1 = con.prepareStatement(query1);

			ps1.setString(1, customerId);

			ResultSet rs = ps1.executeQuery();

			if (rs.next())
			{
				String paymentStatus = rs.getString("PAYMENT_STATUS");

				if (paymentStatus.equalsIgnoreCase("Success"))
				{
					String query2 = "UPDATE MovieBookingDetails "
							+ "SET STATUS='Confirmed' "
							+ "WHERE BOOKING_ID=? AND CUSTOMER_ID=?";

					PreparedStatement ps2 = con.prepareStatement(query2);

					ps2.setString(1, bookingId);
					ps2.setString(2, customerId);

					ps2.executeUpdate();

					con.commit();

					System.out.println("Payment successful.");
					System.out.println("Booking confirmed.");
				}
				else
				{
					// Rollback to savepoint
					con.rollback(savepoint);

					// Release the seat
					String query3 = "UPDATE MovieSeatAvailability "
							+ "SET AVAILABLE_SEATS=AVAILABLE_SEATS+1 "
							+ "WHERE MOVIE_ID=("
							+ "SELECT MOVIE_ID FROM MovieBookingDetails "
							+ "WHERE BOOKING_ID=? )";

					PreparedStatement ps3 = con.prepareStatement(query3);

					ps3.setString(1, bookingId);

					ps3.executeUpdate();

					con.commit();

					System.out.println("Payment failed.");
					System.out.println("Seat released.");
				}
			}
			else
			{
				System.out.println("Customer payment record not found.");
			}
		}
		catch (Exception e)
		{
			try
			{
				con.rollback();
			}
			catch (Exception e1)
			{
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
	}

	// Task 4 : Cancel Ticket
	public void cancelTicket(String bookingId, String customerId)
	{
		try
		{
			String query1 = "SELECT MOVIE_ID, STATUS "
					+ "FROM MovieBookingDetails "
					+ "WHERE BOOKING_ID=? AND CUSTOMER_ID=?";

			PreparedStatement ps1 = con.prepareStatement(query1);

			ps1.setString(1, bookingId);
			ps1.setString(2, customerId);

			ResultSet rs = ps1.executeQuery();

			if (rs.next())
			{
				String movieId = rs.getString("MOVIE_ID");
				String status = rs.getString("STATUS");

				if (status.equalsIgnoreCase("Pending Payment"))
				{
					String query2 = "DELETE FROM MovieBookingDetails "
							+ "WHERE BOOKING_ID=? AND CUSTOMER_ID=?";

					PreparedStatement ps2 = con.prepareStatement(query2);

					ps2.setString(1, bookingId);
					ps2.setString(2, customerId);

					ps2.executeUpdate();

					con.commit();

					System.out.println("Pending ticket cancelled.");
				}
				else if (status.equalsIgnoreCase("Confirmed"))
				{
					String query3 = "UPDATE MovieBookingDetails "
							+ "SET STATUS='Cancelled' "
							+ "WHERE BOOKING_ID=? AND CUSTOMER_ID=?";

					PreparedStatement ps3 = con.prepareStatement(query3);

					ps3.setString(1, bookingId);
					ps3.setString(2, customerId);

					ps3.executeUpdate();

					String query4 = "UPDATE MovieSeatAvailability "
							+ "SET AVAILABLE_SEATS=AVAILABLE_SEATS+1 "
							+ "WHERE MOVIE_ID=?";

					PreparedStatement ps4 = con.prepareStatement(query4);

					ps4.setString(1, movieId);
					
					ps4.executeUpdate();

					con.commit();

					System.out.println("Ticket cancelled successfully.");
					System.out.println("Seat released.");
				}
				else
				{
					System.out.println("Ticket cannot be cancelled.");
				}
			}
			else
			{
				System.out.println("Booking not found.");
			}
		}
		catch (Exception e)
		{
			try
			{
				con.rollback();
			}
			catch (Exception e1)
			{
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
	}

	public static void main(String[] args) throws Exception
	{
		PracticeProgramOnTransactionManagementSystem obj = new PracticeProgramOnTransactionManagementSystem();

		Scanner sc = new Scanner(System.in);

		System.out.println("1. Book Movie Ticket");
		System.out.println("2. Check Availability");
		System.out.println("3. Handle Payment");
		System.out.println("4. Cancel Ticket");

		System.out.print("Enter your choice : ");
		int choice = sc.nextInt();

		switch (choice)
		{

		case 1:

			System.out.print("Enter Movie ID : ");
			String movieId = sc.next();

			System.out.print("Enter Customer ID : ");
			String customerId = sc.next();

			System.out.print("Enter Seat Number : ");
			int seatNumber = sc.nextInt();

			obj.bookTicket(movieId, customerId, seatNumber);

			break;

		case 2:

			System.out.print("Enter Movie ID : ");
			movieId = sc.next();

			obj.checkAvailability(movieId);

			break;


		case 3:

			System.out.print("Enter Booking ID : ");
			String bookingId = sc.next();

			System.out.print("Enter Customer ID : ");
			customerId = sc.next();

			obj.handlePayment(bookingId, customerId);

			break;

		case 4:

			System.out.print("Enter Booking ID : ");
			bookingId = sc.next();

			System.out.print("Enter Customer ID : ");
			customerId = sc.next();

			obj.cancelTicket(bookingId, customerId);

			break;

		default:
			System.out.println("Invalid choice.");
		}
		
		sc.close();
	}
}

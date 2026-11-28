package com.bank.customer;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;
import java.util.Scanner;

public class CustomerDashboard
{
	CustomerRegistration cr = new CustomerRegistration();

	Scanner sc = new Scanner(System.in);

	Connection con = cr.connect();

	String accountNo;
	String pin;

	public CustomerDashboard(String accountNo, String pin)
	{
		this.accountNo = accountNo;
		this.pin = pin;
	}

	public void performOperations()
	{
		IO.println("1. Check Account Balance");
		IO.println("2. Deposit Money");
		IO.println("3. Withdraw Money");
		IO.println("4. Transfer Money");
		IO.println("5. Mini Statement");
		IO.println("6. Change PIN");
		IO.println("7. Update Profile");
		IO.println("8. Close Account");
		IO.println("9. Logout");

		IO.println("\nEnter Your Choice : ");
		int choice = sc.nextInt();

		switch(choice)
		{
			case 1 ->
			{
				checkAccountBalance();
			}

			case 2 ->
			{
				depositMoney();
			}

			case 3 ->
			{
				withdrawMoney();
			}

			case 4 ->
			{
				transferMoney();
			}

			case 5 ->
			{
				miniStatement();
			}

			case 6 ->
			{
				changePin();
			}

			case 7 ->
			{
				updateProfile();
			}

			case 8 ->
			{
				closeAccount();
			}

			case 9 ->
			{
				logout();
			}

			default ->
			{
				IO.println("Invalid Choice");
			}
		}
	}

	public void checkAccountBalance()
	{
		String sqlQuery3 = "select BALANCE from account where ACCOUNT_NO=? and PIN=?";

		try
		{
			PreparedStatement pstmt3 = con.prepareStatement(sqlQuery3);

			pstmt3.setString(1, accountNo);
			pstmt3.setString(2, pin);

			ResultSet rs = pstmt3.executeQuery();

			if(rs.next())
			{
				double balance = rs.getDouble("BALANCE");

				IO.println("Account Balance: " + balance);
			}
			else
			{
				IO.println("Invalid Account or PIN");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public void depositMoney()
	{
		sc.nextLine();

		try {
			
			IO.println("Enter amount to deposit : ");
			double depAmount = Double.parseDouble(sc.nextLine());

			if(depAmount <= 0)
			{
				throw new IllegalArgumentException("Invalid Amount!!");
			}

			String txnId = "TXN" + System.currentTimeMillis();

			IO.println("Enter Transaction Date (yyyy-mm-dd) : ");
			String dateInput = sc.nextLine();
			
			Date date;

			try
			{
				date = Date.valueOf(dateInput);
			}
			catch(IllegalArgumentException e)
			{
				throw new IllegalArgumentException("Invalid Date!! Enter date in yyyy-mm-dd format");
			}

			String sqlQuery1 = "update account set balance = balance + ? where account_no=? and pin=?";

			String sqlQuery2 = "select balance from account where account_no=? and pin=?";

			String sqlQuery3 = "insert into transaction values (?, ?, ?, ?, ?, ?)";

		
			con.setAutoCommit(false);

			//
			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery1);

			pstmt1.setDouble(1, depAmount);
			pstmt1.setString(2, accountNo);
			pstmt1.setString(3, pin);

			int rowCount = pstmt1.executeUpdate();

			if(rowCount == 0)
			{
				throw new IllegalArgumentException("Invalid Account or PIN");
			}

			//
			PreparedStatement pstmt2 = con.prepareStatement(sqlQuery2);

			pstmt2.setString(1, accountNo);
			pstmt2.setString(2, pin);

			ResultSet rs = pstmt2.executeQuery();
			
			if(!rs.next())
			{
				throw new IllegalArgumentException("Invalid Account or PIN");
			}

			double balance = rs.getDouble(1);

			//
			PreparedStatement pstmt3 = con.prepareStatement(sqlQuery3);

			pstmt3.setString(1, txnId);
			pstmt3.setString(2, accountNo);
			pstmt3.setDate(3, date);
			pstmt3.setString(4, "Deposit");
			pstmt3.setDouble(5, depAmount);
			pstmt3.setDouble(6, balance);

			pstmt3.executeUpdate();

			con.commit();

			IO.println("Deposit Successful");
			IO.println("New Balance : " + balance);
			IO.println("Transaction ID : " + txnId);
		}
		catch(IllegalArgumentException e)
		{
			try
			{
				con.rollback();
			}
			catch(Exception ex)
			{
				ex.printStackTrace();
			}

			IO.println(e.getMessage());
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

	public void withdrawMoney()
	{
		sc.nextLine();
		try
		{
			IO.println("Enter Amount to withdraw: ");
			double withdrawAmount = Double.parseDouble(sc.nextLine());
			
			if(withdrawAmount <= 0)
			{
				throw new IllegalArgumentException("Withdraw Amount must be Greater than 0");
			}
			
			String sqlQuery1 = "select balance from account where account_no=? and pin=?";
			
			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery1);

			pstmt1.setString(1, accountNo);
			pstmt1.setString(2, pin);

			ResultSet rs = pstmt1.executeQuery();

			if(rs.next())
			{
			    double balance = rs.getDouble(1);

			    if(balance < withdrawAmount)
			    {
			        throw new IllegalArgumentException("Insufficient Balance");
			    }

			    double newBalance = balance - withdrawAmount;
			    
			    con.setAutoCommit(false);
			    
			    String sqlQuery2 = "update account set balance = balance - ? where account_no=? and pin=?";
			    
			    PreparedStatement pstmt2 = con.prepareStatement(sqlQuery2);
			    pstmt2.setDouble(1, withdrawAmount);
			    pstmt2.setString(2, accountNo);
			    pstmt2.setString(3, pin);
			    
			    int rowCount = pstmt2.executeUpdate();
			    
			    if(rowCount == 0)
			    {
			    		throw new IllegalArgumentException("Invalid Account or PIN");
			    }
			    
			    String txnId = "TXN" + System.currentTimeMillis();

				IO.println("Enter Transaction Date (yyyy-mm-dd) : ");
				String dateInput = sc.nextLine();
				
				Date date;

				try
				{
					date = Date.valueOf(dateInput);
				}
				catch(IllegalArgumentException e)
				{
					throw new IllegalArgumentException("Invalid Date!! Enter date in yyyy-mm-dd format");
				}
			    
			    String sqlQuery3 = "insert into transaction values (?, ?, ?, ?, ?, ?)";

			    PreparedStatement pstmt3 = con.prepareStatement(sqlQuery3);

				pstmt3.setString(1, txnId);
				pstmt3.setString(2, accountNo);
				pstmt3.setDate(3, date);
				pstmt3.setString(4, "Withdraw");
				pstmt3.setDouble(5, withdrawAmount);
				pstmt3.setDouble(6, newBalance);

				pstmt3.executeUpdate();

				con.commit();

				IO.println("Withdrawal Successful!");
				IO.println("Amount : ₹" + withdrawAmount);
				IO.println("New Balance : ₹" + newBalance);
				IO.println("Transaction ID : " + txnId);
			}
			else
			{
			    throw new IllegalArgumentException("Invalid Account Number or PIN");
			}
			
		}
		catch(IllegalArgumentException e)
		{
			try
			{
				con.rollback();
			}
			catch(Exception ex)
			{
				ex.printStackTrace();
			}

			IO.println("Transaction Failed!");
			IO.println(e.getMessage());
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

			IO.println("Transaction Failed!");
			e.printStackTrace();
		}
	}

	public void transferMoney()
	{
		sc.nextLine();
		
		try
		{
			con.setAutoCommit(false);
			
			IO.println("Enter Receiver Account Number: ");
	        String receiverAccountNo = sc.nextLine();

	        IO.println("Enter Amount to Transfer: ");
	        double transferAmount = Double.parseDouble(sc.nextLine());
	        
	        if(transferAmount <= 0)
	        {
	        		throw new IllegalArgumentException("Transfer Amount must be Greater than 0.");
	        }
	        
	        String sqlQuery1 = "select balance from account where ACCOUNT_NO=? and PIN=?";
	        
	        PreparedStatement pstmt = con.prepareStatement(sqlQuery1);
	        
	        pstmt.setString(1, accountNo);
	        pstmt.setString(2, pin);
	        
	        ResultSet rs = pstmt.executeQuery();
	        
	        if(!rs.next())
	        {
	        		throw new IllegalArgumentException("Invalid Sender Account OR Pin");
	        }
	        
	        double senderBalance = rs.getDouble(1);
	        
	        if(senderBalance < transferAmount)
	        {
	        		throw new IllegalArgumentException("Insufficient Balance");
	        }
	        
	        
	        String sqlQuery2 = "select ACCOUNT_NO from account where ACCOUNT_NO=? and STATUS='ACTIVE'";
	        
	        PreparedStatement pstmt2 = con.prepareStatement(sqlQuery2);
	        
	        pstmt2.setString(1, receiverAccountNo);
	        
	        ResultSet rs2 = pstmt2.executeQuery();
	        
	        if(!rs2.next())
	        {
	        		throw new IllegalArgumentException("Receiver Account Not Found");
	        }
	        
	        
	        String sqlQuery3 = "update account set balance = balance - ? where ACCOUNT_NO=? and PIN=?";	
	        
	        PreparedStatement pstmt3 = con.prepareStatement(sqlQuery3);
	        
	        pstmt3.setDouble(1, transferAmount);
	        pstmt3.setString(2, accountNo);
	        pstmt3.setString(3, pin);
	        
	        int senderRowCount = pstmt3.executeUpdate();
	        
	        if(senderRowCount == 0)
	        {
	        		throw new IllegalArgumentException("Sender Account Update Failed");
	        }
	        
	        String sqlQuery4 = "update account set balance = balance + ? where ACCOUNT_NO=? and STATUS='ACTIVE'";
	        
	        PreparedStatement pstmt4 = con.prepareStatement(sqlQuery4);
	        
	        pstmt4.setDouble(1, transferAmount);
	        pstmt4.setString(2, receiverAccountNo);
	        
	        int recieverRowCount = pstmt4.executeUpdate();
	        
	        if(recieverRowCount == 0)
	        {
	        		throw new IllegalArgumentException("Receiver Account Update Failed");
	        }
	        
	        
	        String sqlQuery5 = "select balance from account where ACCOUNT_NO=?";

	        PreparedStatement pstmt5 = con.prepareStatement(sqlQuery5);

	        pstmt5.setString(1, accountNo);

	        ResultSet rs3 = pstmt5.executeQuery();

	        if(!rs3.next())
	        {
	        		throw new IllegalArgumentException("Amt is not fetch");
	        }

	        double newSenderBalance = rs3.getDouble("BALANCE");
	        
	     // Generate transaction ID
	        String txnId = "TXN" + System.currentTimeMillis();

	        IO.println("Enter Transaction Date (yyyy-mm-dd) : ");

	        String dateInput = sc.nextLine();

	        Date date;

	        try
	        {
	            date = Date.valueOf(dateInput);
	        }
	        catch(IllegalArgumentException e)
	        {
	            throw new IllegalArgumentException("Invalid Date!! Enter date in yyyy-mm-dd format");
	        }
	        
	        String sqlQuery6 = "insert into transaction values (?, ?, ?, ?, ?, ?)";

	        PreparedStatement pstmt6 = con.prepareStatement(sqlQuery6);

	        pstmt6.setString(1, txnId);
	        pstmt6.setString(2, accountNo);
	        pstmt6.setDate(3, date);
	        pstmt6.setString(4, "Transfer");
	        pstmt6.setDouble(5, transferAmount);
	        pstmt6.setDouble(6, newSenderBalance);

	        pstmt6.executeUpdate();

	        con.commit();

	        IO.println("Transfer Successful!");
	        IO.println("Transferred Amount : ₹" + transferAmount);
	        IO.println("Receiver Account : " + receiverAccountNo);
	        IO.println("New Balance : ₹" + newSenderBalance);
	        IO.println("Transaction ID : " + txnId);
	        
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

		    IO.println("Transfer Failed!");
		    IO.println(e.getMessage());
		}
	}

	public void miniStatement()
	{

	}

	public void changePin()
	{

	}

	public void updateProfile()
	{

	}

	public void closeAccount()
	{

	}

	public void logout()
	{
		IO.println("Logout Successful");
	}
}
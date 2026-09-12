package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;

public class JdbcApp5_1 
{
	static Scanner sc = new Scanner(System.in);
	
	public void AddPatientData(Connection con)
	{
		try
		{
			IO.println("------Adding Patient Data-----");
			
			IO.println("Enter patient Id : ");
			String pid1 = sc.nextLine();
			
			IO.println("Enter patient Name : ");
			String pname1 = sc.nextLine();
			
			IO.println("Enter patient Age : ");
			int page1 = Integer.parseInt(sc.nextLine());
			
			IO.println("Enter patient Contact : ");
			long pcon1 = Long.parseLong(sc.nextLine());
			
			PreparedStatement pstmt1 = con.prepareStatement("insert into patient values(?, ?, ?, ?)");
			
			pstmt1.setString(1, pid1);
			pstmt1.setString(2, pname1);
			pstmt1.setInt(3, page1);
			pstmt1.setLong(4, pcon1);
			
			int rowCount1 = pstmt1.executeUpdate();
			
			if(rowCount1 > 0)
			{
				IO.println(pid1+" patient Data Inserted");
			} else {
				IO.println(pid1+" Patient Database NOT Updated");
			}
		}
		catch(SQLIntegrityConstraintViolationException e)
        {
            IO.println("Duplicate Patient ID is NOT allowed");
        }
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void ViewAllPatientsData(Connection con)
	{
		try
		{
			IO.println("-----View All Patients Data-----");
			
			PreparedStatement pstmt2 = con.prepareStatement("select * from patient");
			
			ResultSet rs2 = pstmt2.executeQuery();
			
			while(rs2.next())
			{
				IO.println(rs2.getString(1)+" "+rs2.getString(2)+" "+rs2.getInt(3)+" "+rs2.getLong(4));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void ViewSpecificPatientData(Connection con)
	{
		try
		{
			IO.println("------View Specific Patient Data-----");
			
			IO.println("Enter patient Id : ");
			String pid3 = sc.nextLine();
			
			PreparedStatement pstmt3 = con.prepareStatement("select * from patient where pid=?");
			
			pstmt3.setString(1, pid3);
			
			ResultSet rs3 = pstmt3.executeQuery();
			
			if(rs3.next())
			{
				IO.println(rs3.getString(1)+" "+rs3.getString(2)+" "+rs3.getInt(3)+" "+rs3.getLong(4));
			} else
			{
				IO.println(pid3+" is not FOUND");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void UpdateSpecificPatientData(Connection con)
	{
		try
		{
			IO.println("------Update Specific Patient Data-----");
			
			IO.println("Enter patient Id : ");
			String pid4 = sc.nextLine();
			
			IO.println("Enter patient Age : ");
			int page4 = Integer.parseInt(sc.nextLine());
			
			PreparedStatement pstmt4 = con.prepareStatement("update patient set age=? where pid=?");
			
			pstmt4.setInt(1, page4);
			pstmt4.setString(2, pid4);
			
			int rowCount4 = pstmt4.executeUpdate();
			
			if(rowCount4 > 0)
			{
				IO.println(pid4+" Patient Data Updated");
			} else
			{
				IO.println(pid4+" is not FOUND");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void DeletePatientData(Connection con)
	{
		try
		{
			IO.println("------Delete Patient Data-----");
			
			IO.println("Enter patient Id : ");
			String pid5 = sc.nextLine();
			
			PreparedStatement pstmt5 = con.prepareStatement("delete from patient where pid=?");
			
			pstmt5.setString(1, pid5);
			
			int rowCount5 = pstmt5.executeUpdate();
			
			if(rowCount5 > 0)
			{
				IO.println(pid5+" Patient Data Deleted");
			} else {
				IO.println(pid5+" is NOT FOUND");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) 
	{
	}

}

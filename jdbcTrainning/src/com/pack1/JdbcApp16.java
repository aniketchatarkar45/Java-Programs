package com.pack1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

//BLOB & CLOB

public class JdbcApp16 {

	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	
	//BLOB Operation
	String sqlQuery1 = "insert into mydata values(?,?)";
	String sqlQuery2 = "select pic_data from mydata where id=?";
	
	//CLOB Operation
	String sqlQuery3 = "insert into mydata1 values(?,?)";
	String sqlQuery4 = "select file_data from mydata1 where id=?";
	
	Connection connect()
	{
		Connection con = null;
		
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	
		return con;
	}
	
	void meth1()
	{
		IO.println("Passing an Image into Database");
		
		try 
		{
			Connection con = connect();
			
			PreparedStatement pstmt = con.prepareStatement(sqlQuery1);
			pstmt.setString(1, "101");
			
			FileInputStream fis = new FileInputStream("C:\\Users\\anike\\Downloads\\Lord krisna.jpg");
			pstmt.setBlob(2, fis, fis.available());
			
			int rowCount = pstmt.executeUpdate();
			
			if(rowCount == 0)
				throw new RuntimeException("Image NOT Inseted!!!");
		
			IO.println("Image stored in the database");
			
			con.close();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	void meth2()
	{
		IO.println("Reteriving the Image from the Database");
		
		try
		{
			Connection con = connect();
			
			PreparedStatement pstmt = con.prepareStatement(sqlQuery2);
			pstmt.setString(1, "101");
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
			{
				Blob b = rs.getBlob(1);
				
				byte arr[] = b.getBytes(1, (int) b.length());
				
				FileOutputStream fos = new FileOutputStream("C:\\Users\\anike\\Downloads\\Lord krisna1.jpg");
				
				fos.write(arr);
				
				IO.println("Image Reterived!!!");
				fos.close();
			}	
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void meth3()
	{
		IO.println("Passing a file into the Database");
		
		try
		{
			Connection con = connect();
			
			PreparedStatement pstmt = con.prepareStatement(sqlQuery3);
			pstmt.setString(1, "101");
			
			FileReader fr = new FileReader("C:\\Users\\anike\\Downloads\\DATE CONVERSION FUNCTIONS & DATE FUNCTIONS.txt");
			
			pstmt.setClob(2, fr);
			
			int rowCount = pstmt.executeUpdate();
			if(rowCount == 0)
				throw new RuntimeException("File NOT Inserted!!!");
			
			IO.println("File Inserted");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}		
	}
	
	void meth4()
	{
		IO.println("Reteriving the file from the database");
		try
		{
			Connection con = connect();
			
			PreparedStatement pstmt = con.prepareStatement(sqlQuery4);
			pstmt.setString(1, "101");
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
			{
				Clob c = rs.getClob(1);
				
				Reader data = c.getCharacterStream();
				
				BufferedReader br = new BufferedReader(data);
				
				FileWriter fw = new FileWriter("C:\\Users\\anike\\Downloads\\DATE CONVERSION FUNCTIONS & DATE FUNCTIONS01.txt");
				
				String line;
				
				while((line = br.readLine()) != null)
				{
					fw.write(line);
				}
				
				br.close();
				fw.close();
				
				IO.println("File data Retrived");
			}
			else
			{
				System.err.println("Invalid Id");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) 
	{
		JdbcApp16 obj = new JdbcApp16();
//		obj.meth1();
//		obj.meth2();
//		obj.meth3();
		obj.meth4();
	}
}
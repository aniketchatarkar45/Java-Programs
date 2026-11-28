package com.pack1;

import java.sql.CallableStatement;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class JdbcApp10 
{
	
	String driver = "oracle.jdbc.OracleDriver";
	String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	String DBuname = "scott";
	String DBpwd = "tiger";
	
	Scanner sc = new Scanner(System.in);
	 
	Connection connect() {

        Connection con = null;

        try {
            Class.forName(driver);

            con = DriverManager.getConnection(
                    DBurl,
                    DBuname,
                    DBpwd
            );

            System.out.println("Connected to DataBase\n");
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
	
	void InsertData()
	{
		IO.println("Implementing Callable Statement");
		
		try
		{
			Connection con = connect();
			CallableStatement cstmt = con.prepareCall("{call InsertEmpData(?, ?, ?, ?, ?)}");
			
			IO.println("Enter emp Id : ");
			String eid = sc.nextLine();
			
			IO.println("Enter emp Name : ");
			String ename = sc.nextLine();
			
			IO.println("Enter emp Desg : ");
			String edesg = sc.nextLine();
			
			IO.println("Enter basic Salary : ");
			int ebsal = Integer.parseInt(sc.nextLine());
			
			float tsal = (ebsal + (0.35f * ebsal) + (0.10f * ebsal));
			
			cstmt.setString(1, eid);
			cstmt.setString(2, ename);
			cstmt.setString(3, edesg);
			cstmt.setInt(4, ebsal);
			cstmt.setFloat(5, tsal);
			
			cstmt.execute();
			
			IO.println("Data Inseted!!");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void retrieveData()
    {
    		IO.println("Implementing Callable Statement to retrieve the data Using Procedures");
    		
    		try
    		{
    			Connection con = connect();
    			CallableStatement cstmt = con.prepareCall("{call RetrieveEmpDetails(?, ?, ?, ?, ?)}");
    			IO.println("Connection created\n");
    			
    			IO.println("Enter Employee Id : ");
    			String eid = sc.nextLine();
    			
    			cstmt.setString(1, eid);
    			cstmt.registerOutParameter(2, Types.VARCHAR);
    			cstmt.registerOutParameter(3, Types.VARCHAR);
    			cstmt.registerOutParameter(4, Types.INTEGER);
    			cstmt.registerOutParameter(5, Types.FLOAT);
    			
    			cstmt.execute();
    			
    			IO.println("***** Employee Details *****");
    			IO.println("Employee ID : "+eid);
    			IO.println("Employee Name : "+cstmt.getString(2));
    			IO.println("Employee Designation : "+cstmt.getString(3));
    			IO.println("Employee Basic Salary : "+cstmt.getInt(4));
    			IO.println("Employee Total Salary : "+cstmt.getFloat(5));
    			
    		}
    		catch(SQLException e)
    		{
    			IO.println("Employee ID is NOT available!!!");
    		}
    		catch(Exception e)
    		{
    			e.printStackTrace();
    		}
    }
	
	void retrieveTSAL()
	{
		IO.println("Implementing Callable Statement through Functions");
		
		try
		{
			Connection con = connect();
			CallableStatement cstmt = con.prepareCall("{call ?:= retrievetsal(?)}");
			
			IO.print("Enter Employee Id : ");
			String eid = sc.nextLine();
			
			cstmt.setString(2, eid);
			cstmt.registerOutParameter(1, Types.FLOAT);
			cstmt.execute();
			
			IO.println("Employee Id : "+eid+" Total salary is = "+cstmt.getFloat(1));
			
		}
		catch(SQLException e)
		{
			IO.println("Employee ID is NOT available!!!");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		JdbcApp10 obj = new JdbcApp10();
//		obj.InsertData();
//		obj.retrieveData();
		obj.retrieveTSAL();
	}
}

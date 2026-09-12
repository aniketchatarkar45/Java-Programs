package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;


public class JdbcApp5 {

	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	
	Scanner sc = new Scanner(System.in);
	
	public Connection connect()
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
	
	void operations()
	{
		Connection con = connect();
		
		JdbcApp5_1 object = new JdbcApp5_1();
		
		try
		{
			while(true)
			{
				IO.println("------------Welcomo to Patient Databse");
				IO.println("Choose Your Options\n");
				IO.println("1) Add Patient Data");
				IO.println("2) View Patient Data");
				IO.println("3) Reterive Patient Data");
				IO.println("4) Update Patient Data");
				IO.println("5) Delete Patient Data");
				IO.println("6) Exit");
				
				IO.print("\nChoose option : ");
				
				int choice = Integer.parseInt(sc.nextLine());
				
				switch(choice)
				{
					case 1 -> object.AddPatientData(con);
					case 2 -> object.ViewAllPatientsData(con);
					case 3 -> object.ViewSpecificPatientData(con);
					case 4 -> object.UpdateSpecificPatientData(con);
					case 5 -> object.DeletePatientData(con);
					case 6 -> {
						IO.println("Thank you for Visiting!!");
						IO.println("Have a great Day");
						System.exit(0);
					}
					default -> IO.println("Invalid Input!!! Try Again");
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public static void main(String[] args)
	{
		JdbcApp5 obj = new JdbcApp5();
		obj.operations();
	}

}

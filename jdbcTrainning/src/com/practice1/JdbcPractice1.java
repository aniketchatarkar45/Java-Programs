package com.practice1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcPractice1 
{
	private String driver = "oracle.jdbc.OracleDriver";
	private String dburl = "jdbc:oracle:thin:@localhost:1521:free";
	private String dbname = "scott";
	private String dbpwd = "tiger";

	private String sqlQuery1 = "insert into Product1 values(?, ?, ?, ?)";
	private String sqlQuery2 = "select * from Product1";
	private String sqlQuery3 = "select * from Product1 where code=?";
	private String sqlQuery4 = "update Product1 set price=?, qty=qty+? where code=?";
	private String sqlQuery5 = "delete from Product1 where code=?";

	final Scanner sc = new Scanner(System.in);

	Connection connect()
	{
		Connection con = null;

		try
		{		
			Class.forName(driver);
			con = DriverManager.getConnection(dburl, dbname, dbpwd);
			System.out.println("Connected to DataBase\n");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return con;
	}

	public void UserChoiceOperation()
	{
		try(sc)
		{
			Connection con = connect();

			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery1);
			PreparedStatement pstmt2 = con.prepareStatement(sqlQuery2);
			PreparedStatement pstmt3 = con.prepareStatement(sqlQuery3);
			PreparedStatement pstmt4 = con.prepareStatement(sqlQuery4);
			PreparedStatement pstmt5 = con.prepareStatement(sqlQuery5);

			while(true)
			{
				System.out.println("======Operations Choice======");
				System.out.println("\t1.AddProduct"
						+ "\n\t2.ViewAllProducts"
						+ "\n\t3.ViewProductByCode"
						+ "\n\t4.UpdateProductByCode(price-qty)"
						+ "\n\t5.DeleteProductByCode"
						+ "\n\t6.Exit");

				IO.println("Enter Your Choice: ");

				int choice = Integer.parseInt(sc.nextLine());

				switch(choice)
				{
					case 1 ->
					{
						IO.println("---------Insert Product Details----------");

						System.out.println("Enter the Product code: ");
						String productC = sc.nextLine();

						System.out.println("Enter Product name: ");
						String productN = sc.nextLine();

						System.out.println("Enter Product price: ");
						float productP = Float.parseFloat(sc.nextLine());

						System.out.println("Enter Prouct quantity: ");
						int productQty = Integer.parseInt(sc.nextLine());

						pstmt1.setString(1, productC);
						pstmt1.setString(2, productN);
						pstmt1.setFloat(3, productP);
						pstmt1.setInt(4, productQty);

						int rowCount1 = pstmt1.executeUpdate();

						if(rowCount1 == 0)
						{
							throw new Exception();
						}
						else
						{
							IO.println("Product Added Successfully!!!");
						}
					}

					case 2 ->
					{
						ResultSet rs = pstmt2.executeQuery();

						IO.println("--------Product Details--------");

						while(rs.next())
						{
							IO.println(rs.getString(1) + "\t"
									+ rs.getString(2) + "\t"
									+ rs.getFloat(3) + "\t"
									+ rs.getInt(4));
						}
					}

					case 3 ->
					{
						System.out.println("Enter the Produc-Code to display details:");

						String productC2 = sc.nextLine();

						pstmt3.setString(1, productC2);

						ResultSet rs2 = pstmt3.executeQuery();

						if(rs2.next())
						{
							IO.println(rs2.getString(1) + "\t"
									+ rs2.getString(2) + "\t"
									+ rs2.getFloat(3) + "\t"
									+ rs2.getInt(4));
						}
					}

					case 4 ->
					{
						System.out.println("Enter the Product-Code to update Price and qty:");

						String productC3 = sc.nextLine();

						pstmt3.setString(1, productC3);

						ResultSet rs3 = pstmt3.executeQuery();

						if(rs3.next())
						{
							System.out.println("Old Price :" + rs3.getFloat(3));

							System.out.println("Enter Product price: ");
							float productP2 = Float.parseFloat(sc.nextLine());

							System.out.println("Existing qty :" + rs3.getInt(4));

							System.out.println("Enter Prouct quantity: ");
							int productQty2 = Integer.parseInt(sc.nextLine());

							pstmt4.setFloat(1, productP2);
							pstmt4.setInt(2, productQty2);
							pstmt4.setString(3, productC3);

							int rowCount2 = pstmt4.executeUpdate();

							if(rowCount2 > 0)
							{
								IO.println("Product Updated Successfully...");
							}						
						}
						else 
						{
							System.out.println("Invalid Product-Code....");
						}
					}

					case 5 ->
					{
						System.out.println("Enter the Product-Code to delete details:");

						String productC4 = sc.nextLine();

						pstmt5.setString(1, productC4);

						int rowCount3 = pstmt5.executeUpdate();

						if(rowCount3 > 0)
						{
							IO.println("Product Deleted Successfully...");
						}
						else 
						{
							System.out.println("Invalid Product-Code....");
						}
					}

					case 6 ->
					{
						System.out.println("Operations Stopped....");
						System.exit(0);
					}

					default -> System.err.println("Invalid Choice!!!");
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
		new JdbcPractice1().UserChoiceOperation();
	}
}
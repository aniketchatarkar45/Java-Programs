package com.pack1;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

import javax.sql.RowSetMetaData;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class JdbcApp15 
{
	private String driver = "oracle.jdbc.OracleDriver";
	private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
	private String DBuname = "scott";
	private String DBpwd = "tiger";
	
	String sqlQuery = "select efname, flname from employee where eid=?";
	
	public Connection connect()
	{
		Connection con = null;
		
		try 
		{
			Class.forName(driver);
			con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		return con;
	}
	
	void meth1()
	{
		Connection con = connect();
		
		try 
		{
			
			PreparedStatement pstmt = con.prepareStatement(sqlQuery);
			pstmt.setString(1, "101");
			
			ResultSet rs = pstmt.executeQuery();
			
			DatabaseMetaData dmtdt = con.getMetaData();
			IO.println("\n-----------DatabaseMetaDat-----------");
			IO.println("Database name: "+dmtdt.getDatabaseProductName());
			IO.println("Database Version : "+dmtdt.getDatabaseProductVersion());
			IO.println("Database Driver is : "+dmtdt.getDriverName());
			IO.println("SupportStoreProcedures : "+dmtdt.supportsStoredProcedures());
			
			ParameterMetaData pmtdt = pstmt.getParameterMetaData();
			IO.println("\n-----------DatabaseMetaData-----------");
			IO.println("No of Parameters: "+pmtdt.getParameterCount());
			IO.println("Parameter Type : "+pmtdt.getParameterType(1));
			IO.println("Parameter Mode : "+pmtdt.getParameterMode(1));
			IO.println("isNullable : "+pmtdt.isNullable(1));
			
			ResultSetMetaData rsmtdt = rs.getMetaData();
			IO.println("\n-----------ResultSetMetaData-----------");
			IO.println("No of Columns : "+rsmtdt.getColumnCount());
			IO.println("Name of Column : "+rsmtdt.getColumnName(2));
			IO.println("Size of the Column : "+rsmtdt.getColumnDisplaySize(2));
			IO.println("It is AutoIncrement : "+rsmtdt.isAutoIncrement(2));
			
			
			RowSetFactory rsf = RowSetProvider.newFactory();
			JdbcRowSet jrs = rsf.createJdbcRowSet();
			
			
			jrs.setUrl(DBurl);
			jrs.setUsername(DBuname);
			jrs.setPassword(DBpwd);
			jrs.setCommand(sqlQuery);
			
			jrs.setString(1, "101");
			jrs.execute();
			
			RowSetMetaData rrsmtdt = (RowSetMetaData) jrs.getMetaData();

			IO.println("\n-----------RowSetMetaData-----------");
			IO.println(rrsmtdt.getColumnCount());
			IO.println(rrsmtdt.getColumnName(2));
			IO.println(rrsmtdt.getColumnTypeName(2));
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) 
	{
		new JdbcApp15().meth1();
	}
}

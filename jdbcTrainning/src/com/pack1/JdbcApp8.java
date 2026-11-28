package com.pack1;

import java.util.Scanner;


import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class JdbcApp8 
{
//	private String driver = "oracle.jdbc.OracleDriver";   //Driver will be automatically loaded
    private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
    private String DBuname = "scott";
    private String DBpwd = "tiger";
    
    
    void meth1()
    {
    		IO.println("Implementing JdbcRowSet\n");
    		
    		try
    		{
    			RowSetFactory rsf = RowSetProvider.newFactory();
    			JdbcRowSet jrs = rsf.createJdbcRowSet();
    			jrs.setUrl(DBurl);
    			jrs.setUsername(DBuname);
    			jrs.setPassword(DBpwd);
    			jrs.setCommand("select * from employee");
    			jrs.execute();
    			
    			jrs.last();
    			System.out.println(jrs.getString(1)+" "+jrs.getString(2)+" "+jrs.getString(3)+" "+jrs.getInt(4)+" "+jrs.getString(5));
    			IO.println("----------------");
    			
    			jrs.first();
    			System.out.println(jrs.getString(1)+" "+jrs.getString(2)+" "+jrs.getString(3)+" "+jrs.getInt(4)+" "+jrs.getString(5));
    			IO.println("----------------");
    			
    			jrs.beforeFirst();
    			while(jrs.next())
    			{
    				System.out.println(jrs.getString(1)+" "+jrs.getString(2)+" "+jrs.getString(3)+" "+jrs.getInt(4)+" "+jrs.getString(5));
        			IO.println("----------------");
    			}   			
    		}
    		catch(Exception e)
    		{
    			e.printStackTrace();
    		}
    }
    
    void meth2()
    {
    		IO.println("Implementing CachedRowSet\n");
    		
    		Scanner sc = new Scanner(System.in);
    		
    		try(sc)
    		{
    			RowSetFactory rsf = RowSetProvider.newFactory();
    			CachedRowSet crs = rsf.createCachedRowSet();
    			crs.setUrl(DBurl);
    			crs.setUsername(DBuname);
    			crs.setPassword(DBpwd);
    			crs.setCommand("select * from employee");
    			
    			crs.execute();
    			
    			IO.println("Enter id: ");
    			String eid1 = sc.nextLine();
    			
    			IO.println("Enter your salary: ");
    			int sal = sc.nextInt();
    			
    			while(crs.next())
    			{
    				String eid = crs.getString(1);
    				if(eid1.equals(eid))
    				{
    					System.out.println("Update the Salary for employee: "+ crs.getString(2));
    					crs.updateInt("esal", sal);
    					crs.updateRow();
    					System.out.println(crs.getString(1)+" "+crs.getString(2)+" "+crs.getString(3)+" "+crs.getInt(4)+" "+crs.getString(5));
    				}
    			}
    			crs.acceptChanges();
    		}
    		catch(Exception e)
    		{
    			e.printStackTrace();
    		}
    }
    
	public static void main(String[] args) 
	{
		JdbcApp8 obj = new JdbcApp8();
//		obj.meth1();
		obj.meth2();
	}

}

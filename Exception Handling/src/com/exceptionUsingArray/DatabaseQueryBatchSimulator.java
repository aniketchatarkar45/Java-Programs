package com.exceptionUsingArray;

import java.util.*;

import java.sql.SQLException;

interface QueryService 
{
    public void executeAll(String[] queries) throws SQLException;
}

class MockQueryService implements QueryService
{
    @Override
    public void executeAll(String[] queries) throws SQLException
    {
        IO.println("Checking queries...");

        for(String query : queries)
        {
            if(query.contains("DROP"))
            {
                throw new SQLException("Error: Unsafe SQL detected");
            }
        }

        IO.println("Queries executed");
    }
}

public class DatabaseQueryBatchSimulator
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        try
        {
            IO.print("Enter number of queries : ");
            int size = sc.nextInt();

            String[] queries = new String[size];

            sc.nextLine();

            IO.println("Enter queries : ");

            for(int i=0; i<size; i++)
            {
                queries[i] = sc.next();
            }

            IO.println("Executing queries...");

            QueryService obj = new MockQueryService();

            obj.executeAll(queries);
        }
        catch(SQLException e)
        {
            IO.println(e.getMessage());
        }
        
    }
}

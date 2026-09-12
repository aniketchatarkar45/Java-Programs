package com.aniket.try_with_resources;

import java.util.*;

class DatabaseNotConnectedException extends Exception
{
    public DatabaseNotConnectedException()
    {

    }
    public DatabaseNotConnectedException(String Message)
    {
        super(Message);
    }
}

public class DatabaseConnection {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        try(sc)
        {
            IO.println("Enter Database Name: ");
            String databaseName = sc.nextLine();

            if(databaseName.equals(""))
            {
                throw new DatabaseNotConnectedException("Database not connected");
            } else {
                IO.println("Database connected successfully");
            }
        }
        catch(DatabaseNotConnectedException e)
        {
            IO.println(e.getMessage());
        }
    }
}

package com.aniket.try_with_resources;

import java.util.*;

class BedUnavailableException extends Exception
{
    public BedUnavailableException(String msg)
    {
        super(msg);
    }
}

public class HospitalResource 
{
    public static void Main(String[] args) 
    {
        Scanner sc= new Scanner(System.in);
        
        IO.println("Enter Bed Count : ");
        int bedCount = Integer.parseInt(sc.nextLine());

        try(sc)
        {
            if(bedCount == 0)
            {
                throw new BedUnavailableException("No beds available");
            }
            else
            {
                IO.println("Bed allocated successfully");
            }
        }
        catch(BedUnavailableException e)
        {
            IO.println(e.getMessage());
        }
    }
}


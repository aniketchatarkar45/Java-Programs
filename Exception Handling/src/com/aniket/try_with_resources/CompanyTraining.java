package com.aniket.try_with_resources;

import java.util.*;

class TrainingInvalidException extends Exception
{
    public TrainingInvalidException(String msg)
    {
        super(msg);
    }
}

public class CompanyTraining 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        IO.println("Enter Duration in (hr) : ");
        int duration = Integer.parseInt(sc.nextLine());

        try(sc)   //resources closes here in try block
        {
            if(duration < 2)
            {
                throw new TrainingInvalidException("Training duration too short");
            } else
            {
                IO.println("Training completed successfully");
            }
        }
        catch(TrainingInvalidException e)
        {
            IO.println(e.getMessage());
        }
    }
}


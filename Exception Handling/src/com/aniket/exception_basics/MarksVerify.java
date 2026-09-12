package com.aniket.exception_basics;

import java.util.*;

class InvalidMarksException extends Exception
{
    @Override
    public String getMessage()
    {
        return "Invalid marks";
    }
}

public class MarksVerify
{
    public static void main(String args[]) throws InvalidMarksException
    {
        Scanner sc = new Scanner(System.in);
        
        try(sc)
        {
            int marks = Integer.parseInt(IO.readln("Enter your marks: "));

            if(marks >0 && marks <= 100)
            {
                IO.println("Marks accepted");
            } 
            else
            {
                throw new InvalidMarksException();
            }
        }
        catch(Exception e)
        {
            IO.println(e.getMessage());
        }
    }
}

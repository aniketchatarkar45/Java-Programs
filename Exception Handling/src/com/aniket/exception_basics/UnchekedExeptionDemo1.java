package com.aniket.exception_basics;

import java.util.*;

public class UnchekedExeptionDemo1 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        double length = sc.nextDouble();
        double width = sc.nextDouble(); 
        try
        {
            double area = calculateArea(length, width);

            IO.println("Area of rectangle with length "+length+" and width "+width+" is: "+area);
        }   
        catch(IllegalArgumentException e)
        {
            IO.println("IllegalArgumentException caught: "+e.getMessage());
        }    
    }

    public static double calculateArea(double length, double width) throws IllegalArgumentException 
    {
        if(length <= 0 || width <= 0)
        {
            throw new IllegalArgumentException("Dimensions must be positive: length=" + length + ", width=" + width);
        }   
        
        return length * width;
    }
}


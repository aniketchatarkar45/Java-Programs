package com.aniket.exception_basics;

import java.util.Arrays;

public class MultipleTryCatch
{
    public static void main(String[] args)
    {
        try
        {
            String name = null;
            IO.println("Length of your name is : " + name.length());
        }
        catch(NullPointerException e)
        {
            System.err.println("reference variable is pointing to null");
        }

        try
        {
            String val = "Java";
            Integer value = Integer.valueOf(val);
            IO.println(value);
        }
        catch(NumberFormatException e)
        {
            System.err.println("String is not in numeric format");
        }

        try
        {
            Object[] arr = new Integer[3];
            arr[0] = 123;
            arr[1] = 456;
            arr[2] = "Java";

            IO.println(Arrays.toString(arr));
        }
        catch(ArrayStoreException e)
        {
            System.err.println("Cannot store illegal data in the array");
        }
    }
}

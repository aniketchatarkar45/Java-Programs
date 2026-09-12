package com.aniket.exception_propagation;


public class ExceptionPropagationWithUnchecked
{
    public static void main(String[] args)
    {
        IO.println("Main method started !!!");
        m1();
        IO.println("Main method ended !!!");
    }

    public static void m1()
    {
        IO.println("m1 method started !!!");
        
        try
        {
        		m2();
        }
        catch(ArithmeticException e)
        {
        		IO.println("Exception handled by m1 method");
        }

        IO.println("m1 method ended !!!");
    }

    public static void m2()
    {
        IO.println("m2 method started !!!");

        int x = 10 / 0;
        IO.println(x);

        IO.println("m2 method ended !!!");
    }
}

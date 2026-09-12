package com.aniket.exception_basics;

import java.util.Scanner;

class DivisionByZeroException extends ArithmeticException
{
    @Override
    public String getLocalizedMessage()
    {
        return "Division by zero!";
    }
}

public class MultilingualCalculatorException
{
    static int divide(int a, int b) throws DivisionByZeroException
        {
            if(b == 0)
            {
                throw new DivisionByZeroException();
            }

            return a / b;
        }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        try(sc)
        {
        		IO.println("Enter first number: ");
            int num1 = sc.nextInt();
            
            IO.println("Enter second number: ");
            int num2 = sc.nextInt();

            int result = divide(num1, num2);

            IO.println("Result: "+result);
        }
        catch(DivisionByZeroException e)
        {
            IO.println("Error: "+e.getLocalizedMessage());
        }
    }
}

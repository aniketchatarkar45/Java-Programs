package com.aniket.multiple_catch_blocks;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisionWithMultipleCatch {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        try(sc)
        {
        		IO.print("Enter first number: ");
            int a = sc.nextInt();
            
            IO.print("Enter second number: ");
            int b = sc.nextInt();

            int result = a / b;

            IO.println("Result: "+result);
        }
        catch(ArithmeticException e)
        {
            IO.println("Cannot divide by zero");
        }
        catch(InputMismatchException e)
        {
            IO.println("Invalid input type");
        }
    }
}


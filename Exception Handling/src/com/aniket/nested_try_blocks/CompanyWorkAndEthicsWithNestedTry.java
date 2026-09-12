package com.aniket.nested_try_blocks;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CompanyWorkAndEthicsWithNestedTry {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        try(sc)
        {
        		IO.print("Enter working Hours : ");
            int workingHours = sc.nextInt();

            try
            {
                if(workingHours > 12)
                {
                    throw new ArithmeticException("Overwork detected");
                }
                else
                {
                    IO.println("Work ethics maintained");
                }
            }
            catch(ArithmeticException e)
            {
                IO.println(e.getMessage());
            }
        }
        catch(InputMismatchException e)
        {
            IO.println("Invalid input type");
        }
    }
}
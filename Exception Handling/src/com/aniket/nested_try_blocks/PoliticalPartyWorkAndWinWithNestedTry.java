package com.aniket.nested_try_blocks;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PoliticalPartyWorkAndWinWithNestedTry {
	    public static void main(String[] args) 
	    {
	        Scanner sc = new Scanner(System.in);

	        try(sc)
	        {
	        		IO.print("Enter working Hours : ");
	            int workHours = sc.nextInt();

	            try
	            {
	                if(workHours >= 100)
	                {
	                    IO.println("Party wins the election");
	                }
	                else
	                {
	                    throw new ArithmeticException();
	                }
	            }
	            catch(ArithmeticException e)
	            {
	                IO.println("Party loses due to insufficient work");
	            }
	            
	        }
	        catch(InputMismatchException e)
	        {
	            IO.println("Invalid input type");
	        }
	        
	    }
	}

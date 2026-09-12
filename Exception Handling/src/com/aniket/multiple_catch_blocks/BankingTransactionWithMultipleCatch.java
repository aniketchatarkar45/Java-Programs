package com.aniket.multiple_catch_blocks;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankingTransactionWithMultipleCatch {
	    public static void main(String[] args)
	    {
	        Scanner sc = new Scanner(System.in);

	        try(sc)
	        {
	        		IO.print("Enter balance : ");
	            int balance = sc.nextInt();
	            
	            IO.print("Enter withdrawal: ");
	            int withdraw = sc.nextInt();

	            if(withdraw > balance)
	            {
	                throw new ArithmeticException();
	            }

	            IO.println("Remaining balance: "+(balance - withdraw));
	        }
	        catch(ArithmeticException e)
	        {
	            IO.println("Insufficient funds");
	        }
	        catch(InputMismatchException e)
	        {
	            IO.println("Invalid input type");
	        }
	        catch(NullPointerException e)
	        {
	            IO.println("Account details are missing");
	        }
	    }
	}

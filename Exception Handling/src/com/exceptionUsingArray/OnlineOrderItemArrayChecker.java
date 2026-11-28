package com.exceptionUsingArray;

import java.util.Scanner;

class InvalidOrderException extends Exception
{
    public InvalidOrderException()
    {

    }

    public InvalidOrderException(String msg)
    {
        super(msg);
    }
}

abstract class OrderService
{
    public abstract void placeOrder(int[] a) throws InvalidOrderException;
}

class RetailOrderService extends OrderService
{
    @Override
    public void placeOrder(int[] a) throws InvalidOrderException
    {
        for(int i = 0; i < a.length; i++)
        {
            if(a[i] <= 0)
            {
                throw new InvalidOrderException("Error: Invalid order quantity");
            }
        }

        IO.println("Order placed successfully");
    }
}

class WholesaleOrderService extends OrderService
{
    @Override
    public void placeOrder(int[] a) throws InvalidOrderException
    {
        for(int i = 0; i < a.length; i++)
        {
            if(a[i] <= 0)
            {
                throw new InvalidOrderException("Error: Invalid order quantity");
            }
        }

        IO.println("Order placed successfully");
    }
}

public class OnlineOrderItemArrayChecker
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        try(sc)
        {
            IO.println("1. Retail Order");
            IO.println("2. Wholesale Order");

            IO.print("Enter your choice : ");
            int choice = sc.nextInt();

            switch(choice)
            {
                case 1 ->
                {
                    IO.print("Enter a size of array : ");
                    int size = sc.nextInt();

                    int arr[] = new int[size];

                    IO.println("Enter " + size + " order quantities :");

                    for(int i = 0; i < arr.length; i++)
                    {
                        arr[i] = sc.nextInt();
                    }

                    OrderService retail = new RetailOrderService();

                    retail.placeOrder(arr);
                }

                case 2 ->
                {
                    IO.print("Enter a size of array : ");
                    int size = sc.nextInt();

                    int arr[] = new int[size];

                    IO.println("Enter " + size + " order quantities :");

                    for(int i = 0; i < arr.length; i++)
                    {
                        arr[i] = sc.nextInt();
                    }

                    OrderService wholesale = new WholesaleOrderService();

                    wholesale.placeOrder(arr);
                }

                default ->
                {
                    IO.println("Invalid choice");
                }
            }
        }
        catch(InvalidOrderException e)
        {
            IO.println(e.getMessage());
        }
    }
}

package com.aniket.polymorphism;

import java.util.*;

public class PaymentProccessingMethod
{
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);
        
        IO.println("Enter your choice : ");
        int choice = sc.nextInt();

        switch(choice)
        {
            case 1 ->
            {
                Payment payment = new Payment();
                processMultiplePayments(payment);
            }
            case 2 ->
            {
                Payment payment = new CreditCardPayment ();
                processMultiplePayments(payment);
            }
            case 3 ->
            {
                Payment payment = new PayPalPayment();
                processMultiplePayments(payment);
            }
            case 4 ->
            {
                Payment payment = new BankTransferPayment();
                processMultiplePayments(payment);
            }
            default -> IO.println("Invalid choice");
        }
        
        sc.close();
    }

    public static void processMultiplePayments(Payment ...payments)
    {
        for(Payment payment : payments)
        {
            if(payment instanceof Payment)
        {
            payment.processPayment();
        }
        else if(payment instanceof CreditCardPayment)
        {
            payment.processPayment();
        }
        else if(payment instanceof PayPalPayment)
        {
            payment.processPayment();
        }
        else if(payment instanceof BankTransferPayment)
        {
            payment.processPayment();
        }
        }
    }
}

class Payment
{
    public void processPayment()
    {
        IO.println("Processing payment");
    }
}

class CreditCardPayment extends Payment{
    @Override
    public void processPayment()
    {
        IO.println("Processing credit card payment");
    }
}

class PayPalPayment extends Payment{
    @Override
    public void processPayment()
    {
        IO.println("Processing PayPal payment");
    }
}

class BankTransferPayment extends Payment{
    @Override
    public void processPayment()
    {
        IO.println("Processing bank transfer payment");
    }
}





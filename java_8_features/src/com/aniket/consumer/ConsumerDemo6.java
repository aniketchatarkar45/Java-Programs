package com.aniket.consumer;

import java.util.*;

import java.util.function.*;

public class ConsumerDemo6 {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);        

        int noOfTransactions = Integer.parseInt(sc.nextLine());

        Transaction[] transactions = new Transaction[noOfTransactions];

        for(int i=0; i<=noOfTransactions; i++)
        {
            int id = Integer.parseInt(sc.nextLine());
            String name = sc.nextLine();
            int amount = Integer.parseInt(sc.nextLine());
            int balance = Integer.parseInt(sc.nextLine());

            transactions[i] = new Transaction(id, name, amount, balance);
        }
        
        Consumer<Transaction> sendSMS = (t) -> IO.println("SMS to "+t.name+": Rs. "+t.amount+" debited. Balance: Rs. "+t.balance);

        for(Transaction t : transactions)
        {
            sendSMS.accept(t);
        }
        
        sc.close();
    }
}

class Transaction 
{
    int id;
    String name;
    int amount;
    int balance;

    Transaction(int id, String name, int amount, int balance)
    {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.balance = balance;
    }
}

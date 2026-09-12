package com.aniket.oops;

public class BankAccount
{
    long accNumber;
    String holderName;
    double balance;
    double depositedAmount;
    double withdrawnAmount;

    public void setInfo()
    {
        accNumber = Long.parseLong(IO.readln("Enter AC Number : "));
        holderName = IO.readln("Enter Holder Name : ");
        balance = Double.parseDouble(IO.readln("Enter Balance : "));
    }

    public void deposit()
    {
        depositedAmount = Double.parseDouble(IO.readln("Enter amount for deposit : "));
        balance = balance + depositedAmount;

        IO.println("Balance after deposit : " + balance);
    }

    public void withdraw()
    {
        withdrawnAmount = Double.parseDouble(IO.readln("Enter amount to withdraw : "));

        if(withdrawnAmount <= balance)
        {
            balance = balance - withdrawnAmount;
            IO.println("Balance after withdraw : " + balance);
        }
        else
        {
            IO.println("Insufficient Balance");
        }
    }

    public void displayAmount()
    {
        System.out.println("\nAccount Details");
        System.out.println("AC Number      : " + accNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Deposited Amt  : " + depositedAmount);
        System.out.println("Withdrawn Amt  : " + withdrawnAmount);
        System.out.println("Final Balance  : " + balance);
    }

    public static void main(String[] args)
    {
        BankAccount b1 = new BankAccount();

        b1.setInfo();
        b1.deposit();
        b1.withdraw();
        b1.displayAmount();
    }
}
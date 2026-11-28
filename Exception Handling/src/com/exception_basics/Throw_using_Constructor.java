package com.exception_basics;


//✅ YES — constructor CAN throw exception
class BankAccount {
 double balance;

 BankAccount(double balance) throws IllegalArgumentException {
     if (balance < 0) {
         throw new IllegalArgumentException("Balance cannot be negative!");
     }
     this.balance = balance;
 }
}

public class Throw_using_Constructor {
 public static void main(String[] args) {
     try {
         BankAccount acc = new BankAccount(-100); // ❌ throws
     } catch (IllegalArgumentException e) {
         System.out.println("Error: " + e.getMessage());
     }
 }
}
package com.exceptionChaining;

public class ExceptionChainingDemo1 {

    static void method() throws Exception {
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            // wrapping original exception inside new one
            throw new Exception("New Exception", e); // chaining ✅
        }
    }

    public static void main(String[] args) {
        try {
            method();
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause()); // original exception
        }
    }
}
package com.exception_basics;

public class Re_throwingException {

    static void method() {
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Caught in method");
            throw e;  // RE-THROWING same exception ✅
        }
    }

    public static void main(String[] args) {
        try {
            method();
        } catch (ArithmeticException e) {
            System.out.println("Caught in main"); // caught again!
        }
    }
}
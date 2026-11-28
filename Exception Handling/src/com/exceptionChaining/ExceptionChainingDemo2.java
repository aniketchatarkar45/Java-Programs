package com.exceptionChaining;


public class ExceptionChainingDemo2 {

    static void connectDB() throws Exception {
        throw new Exception("DB Connection Failed!");
    }

    static void fetchData() throws Exception {
        try {
            connectDB();
        } catch (Exception e) {
            throw new Exception("Data fetch failed!", e); // chaining ✅
        }
    }

    public static void main(String[] args) {
        try {
            fetchData();
        } catch (Exception e) {
            System.out.println("Message : " + e.getMessage());
            System.out.println("Cause   : " + e.getCause().getMessage());
            System.out.println("---Full Stack---");
            e.printStackTrace();
        }
    }
}
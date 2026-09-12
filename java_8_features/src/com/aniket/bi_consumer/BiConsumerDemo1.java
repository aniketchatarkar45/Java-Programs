package com.aniket.bi_consumer;

import java.util.function.*;

public class BiConsumerDemo1 {
    public static void main(String[] args) 
    {
        BiConsumer<String, Integer> avg = (name, marks) -> 
        {
            IO.println(marks > 85 ? "Excellent Performance" : marks > 50 ? "Average Performance" : "Needs Improvement");
        };

        String name = IO.readln("Enter your Name: ");
        int marks = Integer.parseInt(IO.readln("Enter your Marks: "));

        avg.accept(name, marks);
    }
}


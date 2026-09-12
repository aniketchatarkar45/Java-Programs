package com.aniket.bi_function;

import java.util.function.*;

public class BiFunctionDemo1 {
    public static void main(String[] args) 
    {
        BiFunction<Integer, Double, Double> fare = (a, b) -> a * b;

        int distance = Integer.parseInt(IO.readln("Enter Distace: "));
        double ratePerKm = Double.parseDouble(IO.readln("Enter Rate per KM: "));

        IO.println("Total Fare: "+fare.apply(distance, ratePerKm));
    }
}


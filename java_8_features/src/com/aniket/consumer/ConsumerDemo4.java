package com.aniket.consumer;

public class ConsumerDemo4 {
    public static void main(String[] args) 
    {
        Calculator calc = (a, b) -> a+b;

        int num1 = Integer.parseInt(IO.readln("Enter first Number: ").trim());
        int num2 = Integer.parseInt(IO.readln("Enter second Number: "));

        IO.println("Result = "+calc.calculate(num1, num2));
    }
}
@FunctionalInterface
interface Calculator
{
    int calculate(int a, int b);
}

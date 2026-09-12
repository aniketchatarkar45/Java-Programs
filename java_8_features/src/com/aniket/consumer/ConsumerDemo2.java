package com.aniket.consumer;

import java.util.function.Consumer;

public class ConsumerDemo2 
{
	public static void main(String[] args) 
	{
		int num = Integer.parseInt(IO.readln("Enter a number : "));
		
		IO.println("Original value: "+num);
		Consumer<Integer> makeDouble = (a) -> IO.println("After doubling the value: "+(a + a));
		Consumer<Integer> increaseby3 = (a) -> IO.println("After incrementing the value by 3: "+(a + 3));
		Consumer<Integer> squareValue = (a) -> IO.println("After squaring the value: "+(a * a));
		
		modifyValue(num, makeDouble);
		modifyValue(num, increaseby3);
		modifyValue(num, squareValue);
		
	}
	
	public static void modifyValue(int value, Consumer<Integer> cons)
	{
		cons.accept(value);
	}
}

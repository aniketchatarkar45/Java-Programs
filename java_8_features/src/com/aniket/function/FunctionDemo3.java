package com.aniket.function;

import java.util.function.Function;

public class FunctionDemo3 
{
	public static void main(String[] args)
	{
		int num = Integer.parseInt(IO.readln("Enter a number : "));
		
		Function<Integer, Integer> add = (a) -> a+5;
		Function<Integer, Integer> multiply = (a) -> a*2;
		Function<Integer, Integer> subtracting = (a) -> a-3;
		
//		int res1 = applyFunction(num, add);
//		int res2 = applyFunction(num, multiply);
//		int res3 = applyFunction(num, subtracting);
		
		IO.println("Original Value: "+num);
		IO.println("After adding 5: "+applyFunction(num, add));
		IO.println("After multiplying by 2: "+applyFunction(num, multiply));
		IO.println("After subtracting 3: "+applyFunction(num, subtracting));
	}
	
	public static int applyFunction(int value, Function<Integer, Integer> func)
	{
		return func.apply(value);
	}
	
}

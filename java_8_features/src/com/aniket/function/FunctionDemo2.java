package com.aniket.function;

import java.util.function.Function;

public class FunctionDemo2 
{
	public static void main(String[] args) 
	{
		//It is also possible, we can use both return type and data type same (Integer), but this is not recommended.
		Function<Integer, Integer> f2 = (sum) -> sum + sum;
		
		IO.println("Addition is : "+f2.apply(10));
	}
}

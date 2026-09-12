package com.aniket.supplier;

import java.util.function.Supplier;

public class SupplierDemo2 {

	public static void main(String[] args)
	{
		int num1 = Integer.parseInt(IO.readln("Enter first number :"));
		int num2 = Integer.parseInt(IO.readln("Enter second number :"));
		
		Supplier<Integer> s2 = () ->
		{
			return num1 + num2;
		};
		
		IO.println("Addition : "+s2.get());
	}
}

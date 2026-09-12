package com.aniket.supplier;

import java.util.function.Supplier;

public class SupplierDemo1 
{
	public static void main(String[] args) 
	{
		Supplier<String> s1 = () -> "Hello, Java";
		
		IO.println("Message : "+s1.get());
	}
}

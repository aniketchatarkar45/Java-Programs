package com.aniket.function;

import java.util.function.Function;

public class FunctionDemo1 
{
	public static void main(String[] args) 
	{
		//Data-type is Integer, Return-type is Boolean
		Function<Integer, Boolean> f1 = age -> age >= 13 && age <= 19;
		
		String name = IO.readln("Enter your name : ");
		int myAge = Integer.parseInt(IO.readln("Enter your age : "));
		
		IO.println("Is "+name+" teenager? :"+f1.apply(myAge));
	}
}

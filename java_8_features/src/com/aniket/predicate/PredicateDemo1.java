package com.aniket.predicate;

import java.util.function.Predicate;

public class PredicateDemo1
{
	public static void main(String[] args)
	{
		Predicate<Integer> pre = (age) -> age>=18 ? true : false;
		
		int myAge = Integer.parseInt(IO.readln("Enter your age : "));
		
		IO.println("Is Eligible for vote? : "+pre.test(myAge));
	}
}

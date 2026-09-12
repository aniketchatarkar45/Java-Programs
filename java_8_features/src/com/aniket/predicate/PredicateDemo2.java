package com.aniket.predicate;

import java.util.function.Predicate;

public class PredicateDemo2 
{
	public static void main(String[] args) 
	{
		Predicate<String> p2 = (str) -> str.length()>5;
		
		String myName = IO.readln("Enter your Name : ");
		
		boolean isLength5 = p2.test(myName);
		
		IO.print("Length of "+myName+" is > 5 : "+isLength5);
	}
}

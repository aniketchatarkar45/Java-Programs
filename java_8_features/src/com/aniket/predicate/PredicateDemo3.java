package com.aniket.predicate;

import java.util.function.Predicate;

public class PredicateDemo3
{
	public static void main(String[] args)
	{
//		Predicate<String> p3 = (anyChar) -> anyChar.contains("p");
//		
//		String chars = IO.readln("Enter any String : ");
//		
//		IO.println("Is "+chars+" contains p? : "+p3.test(chars));
		
		Predicate<String> p4 = (firstChar) -> firstChar.startsWith("A");
		
		IO.println("Is Name start with A? :"+p4.test("Mrunal"));
		
		
	}
}

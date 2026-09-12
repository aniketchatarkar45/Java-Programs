package com.aniket.fi;

interface Predicate
{
	boolean verify(int num);
}

public class FunctionalInterfaceDemo2
{
	public static void main(String[] args)
	{
		Predicate pre = (a) -> a%2==0 ? true : false;
		
		IO.println("Is Even number? : "+pre.verify(20));
	}
}

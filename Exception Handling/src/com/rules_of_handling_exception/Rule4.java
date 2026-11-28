package com.rules_of_handling_exception;

import java.io.EOFException;
//import java.io.IOException;

class Parent
{
	public void show() throws EOFException
	{
		
	}
}

class Child extends Parent
{
//	@Override
//	public void show() throws IOException // ICE because IOException is the super class Of EOFException
	{
		IO.println("Exception type must be same type OR sub type");
	}
}

public class Rule4 {

	public static void main(String[] args) 
	{
		/*D)
		 *  If the super class method declare with throws keyword to throw a checked exception, then at the time Of
				method overriding, sub class method may or may not use throws keyword.
			If the Overridden method is also using throws
			keyword to throw checked exception then it must be either SAME exception class or SUB class, it should not be
			SUPER class as well as we can't add more exceptions in the overridden method
		 */

	}

}

package com.rules_of_handling_exception;

public class Rule6 {

	public static void main(String[] args) 
	{
		/*F)
		 *  If we call any method and if the method throws any checked exception OR java.lang.Exception OR
				java.lang.Throwable then handling is compulsory at caller Method otherwise it will generate compilation error
				because Exception and Throwable both are representing checked and Unchecked
		 */
	
//		m1();  //Error, Handling is compulsory
	}
	
	public static void m1() throws Exception
	{
		
	}
}

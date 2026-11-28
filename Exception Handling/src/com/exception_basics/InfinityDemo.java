package com.exception_basics;

public class InfinityDemo {

	public static void main(String[] args)
	{
		IO.println(10/0.0); //Infinity
		IO.println(-10/0.0); //-Infinity
		IO.println(0/0.0); //NaN (Not a number)

		IO.println(10/0);
		IO.println("Program completed");
	}

}

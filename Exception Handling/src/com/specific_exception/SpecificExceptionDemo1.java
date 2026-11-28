package com.specific_exception;

public class SpecificExceptionDemo1 {

	public static void main(String[] args)
	{
		try
		{
			throw new OutOfMemoryError();
		}
		catch(Error e) {
			System.err.println("Out Of memory error");
		}

	}

}

package com.exception_basics;

class Foo {
	
}

public class NonThrowableClassDemo {

	public static void main(String[] args)
	{
		try
        {
//          throw new Foo();      //  We will get compiletion error because Foo class does not belong to exception hierarchy so FOO class not a Throwable object
        }
        catch (Exception e)
        {
          System.out.println(e);
        }
	}

}

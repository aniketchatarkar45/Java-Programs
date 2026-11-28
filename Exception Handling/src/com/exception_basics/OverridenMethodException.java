package com.exception_basics;

import java.io.IOException;

class Parent {
    void show() throws IOException { } // checked exception
}

class Child extends Parent {

    // ✅ Can throw SAME exception
    void show() throws IOException { }

    // ✅ Can throw SUBCLASS of exception
//    void show() throws FileNotFoundException { } // subclass of IOException

    // ❌ Cannot throw NEW/BROADER checked exception
//    void show() throws SQLException { } // Compile Error!

    // ✅ Can throw unchecked exception freely
//    void show() throws RuntimeException { } // always allowed
}

public class OverridenMethodException 
{
	public static void main(String[] args) 
	{
		Parent p1 = new Child();
//		p1.show();
	}
}

package com.rules_of_handling_exception;

class Super
{
	public void show()
	{
		
	}	
}

class Sub extends Super
{
//	@Override
//	public void show() throws CloneNotSupportedException // Compiler Error
	{
		
	}
}

public class Rule3 {

	public static void main(String[] args) 
	{
		//C)  At the time Of method overriding if the super class method does not reporting or throwing checked exception then the overridden method Of sub class not allowed to throw checked exception otherwise it will generate 	compilation error but overridden method can throw Unchecked Exception
		
	}

}

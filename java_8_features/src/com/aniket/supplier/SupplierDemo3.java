package com.aniket.supplier;

import java.util.function.Supplier;

public class SupplierDemo3 
{
	public static void main(String[] args) 
	{
		char oprt = IO.readln("Choose Operation (+, -, *, /) :").charAt(0);
		
		int num1 = Integer.parseInt(IO.readln("Enter first number :"));
		int num2 = Integer.parseInt(IO.readln("Enter second number :"));
		
		Supplier<Integer> s3 = () ->
		{
			int res = 0;
			
			if(oprt == '+')
			{
				res = num1 + num2;
			}
			else if(oprt == '-')
			{
				res = num1 + num2;
			}
			else if(oprt == '*')
			{
				res = num1 + num2;
			}
			else if(oprt == '/')
			{
				res = num1 + num2;
			}
			else {
				res = 0;
			}
			
			return res;
		};
		 
		IO.println("Result : "+s3.get());
	}

}

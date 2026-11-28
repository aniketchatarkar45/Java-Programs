package com.aniket.one_dimensional_basics;

//WAPT read an integer array from user and print sum of odd elements

public class O_SumOfOddNumbers 
{
	public static void main(String[] args) 
	{
		int size = Integer.parseInt(IO.readln("Enter the size of an array: "));
		
		int []arr = new int[size];
		
		int sum = 0;
		
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = Integer.parseInt(IO.readln("Element - "+i+ " : "));
			
			if(arr[i] %2 != 0) 
			{
				sum = sum + arr[i];
			}
		}
		
		IO.println("Sum of ODD no. : "+sum);
	}
}

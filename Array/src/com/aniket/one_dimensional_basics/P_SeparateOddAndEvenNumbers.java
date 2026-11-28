package com.aniket.one_dimensional_basics;

//Separate Odd And Even elements from array.

public class P_SeparateOddAndEvenNumbers 
{
	public static void main(String[] args) 
	{
		int[] arr = {10, 11, 23, 54, 34, 45};
		
		IO.println("The Even elements are : ");
		for(int i=0; i<arr.length; i++) 
		{
			if(arr[i] %2 == 0)
			{
				IO.print(arr[i]+" ");
			} 
		}
		
		IO.println();
		
		IO.println("The Odd elements are : ");
		for(int i=0; i<arr.length; i++) 
		{
			if(arr[i] %2 != 0)
			{
				IO.print(arr[i]+" ");
			} 
		}
		
	}
}

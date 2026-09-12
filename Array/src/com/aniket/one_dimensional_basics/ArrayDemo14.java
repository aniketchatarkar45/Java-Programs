package com.aniket.one_dimensional_basics;

//Searching Operation In Array

public class ArrayDemo14 
{
	public static void main(String[] args) 
	{
		int size = Integer.parseInt(IO.readln("Enter the array size: "));
		
		int[] arr = new int[size];
		
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = Integer.parseInt(IO.readln("Enter the "+(i+1)+" element: "));
		}
		
		int targetElement = Integer.parseInt(IO.readln("Enter the target element: "));
		
		boolean isFound = false;
		
		for(int i=0; i<arr.length; i++)
		{
			if(targetElement == arr[i])
			{
				isFound = true;
				
				IO.println("The element which you have searched is present at index " + i
                );
				
				break;
			} 
		}
		
		if(!isFound) {
			IO.println("The element which you have searched is not present inside the Array.");
		}
	}
}

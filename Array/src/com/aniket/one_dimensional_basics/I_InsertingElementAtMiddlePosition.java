package com.aniket.one_dimensional_basics;

import java.util.Arrays;

class MiddleInsertion
{
	public static int[] insertElementAtTheMiddle(int[] arr, int element)
	{
		 // Create a new array with one extra space
		int[] newArr = new int[arr.length+1]; //10 20 30 100 40 50 60
		
		// Find the middle position
		int middle = arr.length / 2;  
		
		// Copy elements before the middle position
		for(int i=0; i<middle; i++)
		{
			newArr[i] = arr[i];
		}
		
		// Insert the new element at the middle
		newArr[middle] = element;
		
		// Copy the remaining elements
		for(int i=middle; i<arr.length; i++)
		{
			newArr[i+1] = arr[i];
		}
		
		return newArr;
	}
}

public class I_InsertingElementAtMiddlePosition {
	
	//Insert a new Element in the array at middle position.

	public static void main(String[] args) 
	{
		int size = Integer.parseInt(IO.readln("Enter the size of array: "));
	
		int[] arr = new int[size];
		
		for(int i=0; i<arr.length; i++) 
		{
			arr[i] = Integer.parseInt(IO.readln("Enter the "+(i+1)+" element:"));
		}
		IO.println("Original Array: "+Arrays.toString(arr));
		
		int element  = Integer.parseInt(IO.readln("Enter the element to insert in the middle: "));
		
		int[] updatedArray = MiddleInsertion.insertElementAtTheMiddle(arr, element);
		IO.println("Updated Array: "+Arrays.toString(updatedArray));
	}

}

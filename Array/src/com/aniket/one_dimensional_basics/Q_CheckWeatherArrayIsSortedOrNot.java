package com.aniket.one_dimensional_basics;

// Given an array of n integers, return true if the array is sorted in non-decreasing order or not 

public class Q_CheckWeatherArrayIsSortedOrNot 
{

	public static void main(String[] args) 
	{
		int[] arr = {10, 20, 30, 40, 50, 6};
		
		IO.print("Is array is sorted in ascending order: ");
		IO.println(isSortedInAscendingOrder(arr));
	}
	
	public static boolean isSortedInAscendingOrder(int []arr)
	{
		for(int i=0; i<arr.length-1; i++)
		{
			if(arr[i] > arr[i+1])
			{
				return false;
			}
		}
		return true;
	}
}

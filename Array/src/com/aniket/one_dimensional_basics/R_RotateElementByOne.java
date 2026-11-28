package com.aniket.one_dimensional_basics;

import java.util.Arrays;

/*
Given an array of N integers, left rotate the array by one place .?
Input : 1,2,3,4,5
Output :2 3 4 5 1
*/
public class R_RotateElementByOne 
{
	public static void main(String[] args) 
	{
		int[] arr = {1, 2, 3, 4, 5};
		IO.println("Original Array: "+Arrays.toString(arr));
		
		int temp = arr[0];
		
		for(int i=0; i<arr.length-1; i++)
		{
			arr[i] = arr[i+1];
		}
		
		arr[arr.length-1] = temp;
		
		IO.println("Array After Roateting: "+Arrays.toString(arr));
	}
}

package com.aniket.one_dimensional_basics;

import java.util.Arrays;

/*
* You are given an array of integers, your task is to move all the zeros in the array to the end.
Input : [0, 1, 3, 4, 0, 9, 5]
Output : [1, 3, 4, 9, 5, 0, 0]
*/

public class S_MoveAllZerosAtTheEnd 
{
	public static void main(String[] args) 
	{
		int[] arr = {0, 1, 3, 4, 0, 9, 5};
		IO.println("Original Array: "+Arrays.toString(arr));
		
		int temp = 0;
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i] == 0)
			{
				for(int j=i+1; j<arr.length; j++)
				{
					if(arr[j] != 0)
					{
						temp = arr[i];
						arr[i] = arr[j];
						arr[j] = temp;
						
						break;
					}
				}
			}
		}
		
		IO.println("Array After Sorting Zeros: "+Arrays.toString(arr));
	}
}

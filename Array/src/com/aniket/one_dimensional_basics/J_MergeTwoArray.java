package com.aniket.one_dimensional_basics;

import java.util.Arrays;

//WAP to Merge two array into single array.

class MergeTwoArray
{
	public static int[] mergeArray(int[] a, int[] b)
	{
		int[] mergeArray = new int[a.length + b.length];
		
		int position = 0;
		
		// fetch first array elements & insert in the new Array
		for(int element : a)
		{
			mergeArray[position] = element;
			position++;
		}
		
		// fetch second array elements & insert in the new Array
		for(int i=0; i<b.length; i++) 
		{
			mergeArray[position] = b[i];
			position++;
		}
		
		return mergeArray;
	}
}

public class J_MergeTwoArray 
{
	public static void main(String[] args) 
	{
		int []arr1 = {10, 20, 30};
		int []arr2 = {100, 200, 300};
		
		IO.println("Array 1 : "+Arrays.toString(arr1));
		IO.println("Array 2 : "+Arrays.toString(arr2));

		int[] mergedArray = MergeTwoArray.mergeArray(arr1, arr2);
		IO.println("Array after Merging: "+Arrays.toString(mergedArray));
	}
}

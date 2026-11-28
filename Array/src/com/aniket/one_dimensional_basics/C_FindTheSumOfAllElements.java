package com.aniket.one_dimensional_basics;

import java.util.Arrays;

public class C_FindTheSumOfAllElements {

	public static void main(String[] args) {
		
		int[] arr = {100, 200, 300, 400};
		IO.println("Original Array: "+Arrays.toString(arr));
		
		int sumOfElements = FindSum.getSumOfElements(arr);
		IO.println("SUM of array elements: "+sumOfElements);
	}

}

class FindSum
{
	public static int getSumOfElements(int []arr)
	{
		int sum = 0;
		for(int val : arr) {
			sum = sum + val;
		}
		return sum;
	}
	
}
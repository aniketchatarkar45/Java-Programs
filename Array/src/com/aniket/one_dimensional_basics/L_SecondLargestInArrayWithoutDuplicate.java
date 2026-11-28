package com.aniket.one_dimensional_basics;

import java.util.Arrays;

//*** Find the Second largest element in array Without duplicate

public class L_SecondLargestInArrayWithoutDuplicate {

	public static void main(String[] args) 
	{
		int[] arr = {10, 20, 343,300, 4, 54};  //4, 10, 20, 54, 300, 343
		IO.println("Original Array : "+Arrays.toString(arr));
		
		int temp = 0;
		
		for(int i=0; i<arr.length; i++) 
		{
			for(int j=i+1; j<arr.length; j++) 
			{
				if(arr[i] < arr[j]) //Arrange the array in Descending order.
				{
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		IO.println("Ascending order: "+Arrays.toString(arr));
		IO.println("Second Largest: "+arr[1]);
		
	}
}

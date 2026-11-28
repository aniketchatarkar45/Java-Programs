package com.aniket.one_dimensional_basics;

import java.util.Arrays;

public class G_SortingAnArrayInAscending {

	public static void main(String[] args) 
	{
		
		//WAP to sort array in ascending order.	
		
		int []arr = {34, 35, 2, 46, 32, 1, 5, 10};
		IO.println("Original Array: "+Arrays.toString(arr));
		
		int temp = 0;
		
		for(int i=0; i<arr.length; i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i] > arr[j])
				{
					//Swapping
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		IO.print("Array elements after sorting in ascending order: "+ Arrays.toString(arr));
	}
}



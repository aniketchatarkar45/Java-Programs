package com.aniket.one_dimensional_basics;

import java.util.Arrays;

public class H_InsertingElementAtLastPosition {

	public static void main(String[] args) 
	{
		int[] arr = {10, 20, 30, 40};		
		IO.println("Original Array: "+Arrays.toString(arr));
		
		int element = 50;

		int[] newArr = InsertAtLastPosition.insertLast(arr, element);				
		IO.println("Modified Array: "+Arrays.toString(newArr));
		
	}
}

class InsertAtLastPosition
{
	public static int[] insertLast(int[] arr, int element)
	{
		int[] newArr = new int[arr.length+1];
		
		for(int i=0; i<arr.length; i++){
			newArr[i] = arr[i];
		}
		
		newArr[newArr.length-1] = element;
		
		return newArr;
	}
}

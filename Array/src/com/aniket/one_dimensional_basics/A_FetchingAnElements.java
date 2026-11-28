package com.aniket.one_dimensional_basics;

import java.util.Arrays;

public class A_FetchingAnElements {

	//Q1) Different ways to create 1D array and fetching the elements using
	//ordinary for loop /forEach loop and toString() .
	
	public static void main(String[] args) {
		//1st approach
		int arr1[] = new int[3];
		arr1[0] = 10;
		arr1[1] = 20;
		arr1[2] = 30;
		
		IO.println("Fetching the data using Ordinary for loop :");
		for(int i=0; i<arr1.length; i++) {
			IO.println(arr1[i]);
		}
		
		IO.println("Fetching the data using for each loop :");
		int arr2[] = new int[] {40, 50, 60};
		for(int a : arr2) {
			IO.println(a);
		}
		
		IO.println("Fetching the data using toString(int []arr):");
		int arr3[] = new int[] {70, 80, 90};
		IO.println(Arrays.toString(arr3));
	}
}

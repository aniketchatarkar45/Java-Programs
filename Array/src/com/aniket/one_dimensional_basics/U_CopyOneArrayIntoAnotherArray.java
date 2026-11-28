package com.aniket.one_dimensional_basics;

import java.util.Arrays;

public class U_CopyOneArrayIntoAnotherArray 
{
	public static void main(String[] args) 
	{
		int[] original = {10, 20, 30, 40, 50};
		
		IO.println("Original Array: "+Arrays.toString(original));
		
		int[] copied = new int[original.length];
		
		for(int i=0; i<original.length; i++)
		{
			copied[i] = original[i];
		}
		
		IO.println("Copied Array: "+Arrays.toString(copied));
	}
}

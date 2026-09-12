package com.aniket.two_dimensional;

import java.util.Arrays;

public class FindTheFrequency {

	public static void main(String[] args) 
	{
		int[] arr = {4, 1, 6, 4, 4, 1, 1, 1};
		
		IO.println("Original Array: "+Arrays.toString(arr));
			
		IO.print("\nAfter removing duplicates : ");
		for(int i=0; i<arr.length; i++)
		{
//			int c =1;
			int v=1;
			
			for(int j=0; j<arr.length; j++)
			{
//				if(arr[i] == arr[j] && j>i) c++;
				
				if(arr[i] == arr[j] && j<i) v++;
			}
			
			if(v==1)
			{
//				IO.println(arr[i]+" = "+c); 
				
				IO.print(arr[i]+" ");
			}
		}
		
		IO.println();
		
		//Swapping Array by 1
		
		int t = arr[0];
		
		for(int i=0; i<arr.length-1; i++)
		{
			arr[i] = arr[i+1];
		}
		
		arr[arr.length-1] = t;
		
		IO.println("\nAfter after Swapping by 1 : "+Arrays.toString(arr));
	}
}

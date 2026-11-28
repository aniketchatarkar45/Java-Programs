package com.aniket.one_dimensional_basics;

public class X_FindAllDuplicateElements 
{
	public static void main(String[] args) 
	{
		int arr[] = {10, 20, 30, 10, 20, 40, 50, 40};
			
		for(int i=0; i<arr.length; i++)
		{
			for(int j=i+1; j<arr.length; j++)
			{
				if(arr[i] == arr[j])	
				{
					IO.print(arr[j]+" ");
					break;
				}
			}
		}
	}
}
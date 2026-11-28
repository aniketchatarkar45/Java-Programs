package com.aniket.one_dimensional_basics;

public class W_FindTheFrequencyOfEveryElement 
{
	public static void main(String[] args) 
	{
		int arr[] = {10, 20, 30, 10, 20, 40, 50, 40};
	
	
		for(int i=0; i<arr.length; i++)
		{
			boolean alreadyCounted = false;
			
			for(int j=0; j<i; j++)
			{
				if(arr[i] == arr[j])
				{
					alreadyCounted = true;
					break;
				}
			}
			
			if(alreadyCounted)
				continue;
			
			int count = 1;
			
			for(int k = i+1; k<arr.length; k++)
			{
				if(arr[i] == arr[k])
				{
					count++;
				}
			}
			
			IO.println(arr[i]+" occurs "+count+" times");
		}
		
		
		
	}
}

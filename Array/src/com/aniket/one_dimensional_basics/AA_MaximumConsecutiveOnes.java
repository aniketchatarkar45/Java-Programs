package com.aniket.one_dimensional_basics;

public class AA_MaximumConsecutiveOnes {

	public static void main(String[] args) 
	{
		int[] arr = {1,1,0,1,1,1,1,0,1,1,1};
		
		int count = 0;
		int maxCount = 0;
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i] == 1)
			{
				count++;
			} 
			else
			{
				count = 0;
			}
			
			if(count > maxCount)
			{
				maxCount = count;
			}
		}
		
		IO.println("count : "+maxCount);
	}
}

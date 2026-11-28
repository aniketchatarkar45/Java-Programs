package com.aniket.one_dimensional_basics;

public class CC_MoveAllNegativeNumbersToTheBeginning {

	public static void main(String[] args) 
	{
		int[] arr = {10, -5, -2, -10, 90, 49, -1, 9};
		
		int temp;
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i] >= 0)
			{
				for(int j=i+1; j<arr.length; j++)
				{
					if(arr[j] < 0)
					{
						temp = arr[i];
						arr[i] = arr[j];
						arr[j] = temp;
						break;
					}
				}
			}
		}
		
		for(int element : arr)
		{
			IO.print(element+" ");
		}
	}
}

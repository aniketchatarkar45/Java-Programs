package com.aniket.one_dimensional_basics;

//Find the unique element in the array.

public class K_FindUniqueElements {

	public static void main(String[] args) 
	{
		int size = Integer.parseInt(IO.readln("Enter array size: "));
		int[] arr = new int[size];
		
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = Integer.parseInt(IO.readln("Enter the "+(i+1)+" element: "));
		}
		
		for(int i=0; i<arr.length; i++)
		{
			boolean isUnique = true;
			
			for(int j=0; j<arr.length; j++) 
			{
				if(arr[i] == arr[j] && i != j)
				{
					isUnique = false;
					break;
				}
			}
			
			if(isUnique)
			{
				IO.println("Unique element found : "+arr[i]);
			} 
		}
	}
}

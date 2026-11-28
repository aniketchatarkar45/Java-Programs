package com.aniket.one_dimensional_basics;

//WAP to Retrieve And Reverse

public class M_Retrieve_Reverse_arrayElements {
	public static void retriveArrayElements(int[] arr)
	{
		for(int i=0; i<arr.length; i++)
		{
			IO.print(arr[i]+" ");
		}
		IO.println();
	}
	
	public static void reverseArrayElements(int[] arr)
	{
		for(int i=arr.length-1; i>=0; i--)
		{
			IO.print(arr[i]+" ");
		}
		
	}

	public static void main(String[] args) 
	{
		int size = Integer.parseInt(IO.readln("Enter the size of an array: "));
		
		int[] arr = new int[size];
		
		for(int i=0; i<arr.length; i++) 
		{
			arr[i] = Integer.parseInt(IO.readln("Enter the "+(i+1)+" element: "));
		}
		
		System.out.println("The values stored into the array are:");
		retriveArrayElements(arr);
		
	    System.out.println("The values stored into the array in reverse are:");
		reverseArrayElements(arr);
	}

}

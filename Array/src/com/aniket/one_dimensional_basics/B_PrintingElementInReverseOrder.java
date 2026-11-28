package com.aniket.one_dimensional_basics;

import java.util.Arrays;

//Q2) WAP to print the array elements in reverse order. (user input)
//[Array size must be a positive Integer only]

public class B_PrintingElementInReverseOrder
{
	public static void main(String []args) 
	{
		int size = Integer.parseInt(IO.readln("Enter Array Size: "));
		
		int[] arr = new int[size];
		
		//Initializing the array elements dynamically
		for(int i=0; i<size; i++) {
			IO.print("Enter the element at "+i+" index : ");
			arr[i] = Integer.parseInt(IO.readln());
		}
		
		IO.println("Printing the original Array : "+Arrays.toString(arr));
		
		//Print the reverse element of the Array : 10, 20, 30, 40, 50
		IO.print("Printing the Array in reverse Order : ");
		for(int i=arr.length-1; i>=0; i--)
		{
			IO.print(arr[i]+" ");
		}
	}
}


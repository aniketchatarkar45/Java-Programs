package com.aniket.two_dimensional;

import java.util.Arrays;

public class PrintingTwoDimensionalArray 
{
	public static void main(String[] args) 
	{
		int rows = Integer.parseInt(IO.readln("Enter the number of rows: "));
		int cols = Integer.parseInt(IO.readln("Enter the number of cols: "));
		
		IO.println("\nYou need to Enter "+rows+" X "+cols+" = "+(rows*cols)+" elements.");
		
		IO.println();
		
		int[][] arr = new int[rows][cols];  
		
		//Initializing 2D Array
		for(int i=0; i<arr.length; i++)
		{
			for(int j=0; j<arr.length; j++)
			{
				arr[i][j] = Integer.parseInt(IO.readln("Enter the array elements: "));
			}
		}
		
		//Printing 2D Array using Ordinary for loop
		IO.println("\nPrinting 2D Array using Ordinary for loop:");
		for(int i=0; i<arr.length; i++)
		{
			for(int j=0; j<arr.length; j++)
			{
				IO.print(arr[i][j]+" ");
			}
			IO.println();
		}
		
		IO.println("\nPrinting 2D Array using For-each loop:");
		//Printing 2D Array using For-each loop
		for(int[] nums : arr)
		{
			for(int ele : nums)
			{
				IO.print(ele+" ");
			}
			IO.println();
		}
		
		//Printing 2D Array in String format in a single line
		IO.println("\nPrinting 2D Array in String format in a single line:");
		IO.println(Arrays.deepToString(arr));
		
	}
}

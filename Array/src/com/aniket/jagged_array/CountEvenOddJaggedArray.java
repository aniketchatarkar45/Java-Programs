package com.aniket.jagged_array;

import java.util.Scanner;

public class CountEvenOddJaggedArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
				
		IO.print("Enter number of rows: ");
		int noOfRows = sc.nextInt();
		
		int[][] arr = new int[noOfRows][];
		
		for(int i=0; i<arr.length; i++)
		{
			IO.print("\nEnter number of elements in row "+(i+1)+" :");
			int size = sc.nextInt();
			
			arr[i] = new int[size];
			
			for(int j=0; j<arr[i].length; j++)
			{
				IO.print("Enter elements "+(j+1)+" : ");
				arr[i][j] = sc.nextInt();
			}
		}
		
		int evenCount = 0;
		int oddCount = 0;
		
//		for(int i=0; i<arr.length; i++)
//		{
//			for(int j=0; j<arr[i].length; j++)
//			{
//				if(arr[i][j] %2 == 0)
//				{
//					evenCount++;
//				}
//				else {
//					oddCount++;
//				}
//			}
//		}
		
		for(int[] row : arr)
		{
			for(int num : row)
			{
				if(num%2 == 0)
				{
					evenCount++;
				}
				else {
					oddCount++;
				}
			}
		}
		
		IO.println("Even count = "+evenCount);
		IO.println("Odd count = "+oddCount);
		
		sc.close();
	}
}

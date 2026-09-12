package com.aniket.jagged_array;

import java.util.*;

public class SumOfJaggedArray
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        IO.print("Enter number of rows:");
        int noOfRows = sc.nextInt();

        int[][] arr = new int[noOfRows][];

        for(int i=0; i<arr.length; i++)
        {
        		IO.print("\nEnter number of elements in row "+(i+1)+" :");
            int noOfElements = sc.nextInt();

            arr[i] = new int[noOfElements];

            IO.print("\nEnter elements:");
            for(int j=0; j<noOfElements; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }        

        int sum = 0;

        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                sum = sum + arr[i][j];
            }
        }

        IO.println("Sum = "+sum);
        
        sc.close();
    }
}


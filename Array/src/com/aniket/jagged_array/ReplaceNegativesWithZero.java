package com.aniket.jagged_array;

import java.util.*;

public class ReplaceNegativesWithZero
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        IO.print("Enter number of rows:");
        int noOfRows = sc.nextInt();

        if(noOfRows <= 0)
        {
            IO.println("Invalid input");
            System.exit(0);
        }

        int[][] arr = new int[noOfRows][];

        for(int i=0; i<arr.length; i++)
        {
        		IO.print("\nEnter number of elements in row "+(i+1)+" :");
            int noOfElements = sc.nextInt();

            arr[i] = new int[noOfElements];

            for(int j=0; j<noOfElements; j++)
            {
            		IO.print("\nEnter elements:");
                arr[i][j] = sc.nextInt();
            }
        }        


        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if(arr[i][j] < 0)
                {
                    arr[i][j] = 0;
                }
                IO.print(arr[i][j]+" ");
            }
            IO.println();
        }
        
        sc.close();
    }
}


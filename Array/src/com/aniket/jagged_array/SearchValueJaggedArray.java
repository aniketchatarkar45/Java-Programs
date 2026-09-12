package com.aniket.jagged_array;

import java.util.*;

public class SearchValueJaggedArray
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

         IO.print("Enter number of rows:");
        int noOfRows = sc.nextInt();

        if(noOfRows <= 0)
        {
            IO.println("Invalid Input.");
            System.exit(0);
        }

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

        int target = sc.nextInt();

        boolean isFound = false;

        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if(target == arr[i][j])
                {
                    IO.print("Found at row "+(i+1)+" column "+j);
                    isFound = true;
                    break;
                }                
            }
        }

        if(!isFound)
        {
            IO.println("Element not found");
        }
        
        sc.close();
    }
}



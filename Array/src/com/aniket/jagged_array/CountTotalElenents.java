package com.aniket.jagged_array;

import java.util.Scanner;

public class CountTotalElenents
{
    void main()
    {
        Scanner sc = new Scanner(System.in);

         IO.println("Enter number of rows: ");
        int noOfRows = sc.nextInt();

        if(noOfRows <= 0)
        {
            IO.println("Invalid Input.");
            System.exit(0);
        }

        int[][] arr = new int[noOfRows][];

        int count = 0;
        for(int i=0; i<arr.length; i++)
        {
             IO.println("Enter number of elements in row "+(i+1)+":");
            int noOfElements = sc.nextInt();

            arr[i] = new int[noOfElements];

             count = count + noOfElements;

            for(int j=0; j<arr[i].length; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }

        IO.println("Total elements = "+count);
        
        sc.close();
    }
}

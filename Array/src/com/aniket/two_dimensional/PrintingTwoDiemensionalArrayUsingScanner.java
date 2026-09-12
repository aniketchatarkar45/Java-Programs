package com.aniket.two_dimensional;

import java.util.Arrays;
import java.util.Scanner;

public class PrintingTwoDiemensionalArrayUsingScanner 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        IO.print("Enter the number of rows : ");
        int rows = Integer.parseInt(sc.nextLine());

        IO.print("Enter the number of columns : ");
        int cols = Integer.parseInt(sc.nextLine());

        int[][] numbers = new int[rows][cols];

        // Using for loop to initialize the 2D array
        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                numbers[i][j] = sc.nextInt();
            }
        }

        IO.println("Printing 2D elements approach 1: deepToString() method:");
        IO.println(Arrays.deepToString(numbers));

        IO.println("Printing 2D elements approach 2: for-each loop:");

        for(int[] num : numbers)
        {
            for(int element : num)
            {
                IO.print(element + " ");
            }
            IO.println();
        }

        IO.println("Printing 2D elements approach 3: ordinary for loop:");

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                IO.print(numbers[i][j] + " ");
            }
            IO.println();
        }

        sc.close();
    }
}
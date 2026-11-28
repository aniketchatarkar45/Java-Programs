package com.aniket.one_dimensional_basics;

import java.util.*;

public class HH_ElementsAboveTarget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        IO.print("Enter number of rows:");
        int noofrows = sc.nextInt();

        int[][] arr = new int[noofrows][];

        for(int i =0; i<arr.length; i++) {
            
            int size = sc.nextInt();

            arr[i] = new int[size];

            for(int j=0; j<arr[i].length; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }        

        int comparisonNum = sc.nextInt();

        for(int[] a : arr)
        {
            for(int res : a)
            {
                if(res > comparisonNum)
                {
                    IO.print(res+" ");
                }
            }
            IO.println();
        }
        
        sc.close();
    }
}


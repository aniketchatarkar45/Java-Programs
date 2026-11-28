package com.aniket.one_dimensional_basics;

import java.util.*;

public class BB_MedianOfArray {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        IO.println("Enter 1st array size : ");
        int size1 = sc.nextInt();
        
        int arr1[] = new int[size1];

        for(int i=0; i<arr1.length; i++)
        {
            arr1[i] = sc.nextInt();
        }

        IO.println("Enter 2nd array size : ");
        int size2 = sc.nextInt();
        
        int arr2[] = new int[size2];

        for(int i=0; i<arr2.length; i++)
        {
            arr2[i] = sc.nextInt();
        }

        int k = 0;

        int []arr3 = new int[size1 + size2];
        
        for(int i=0; i<arr1.length; i++)
        {
            arr3[k++] = arr1[i];
        }

        for(int i=0; i<arr2.length; i++)
        {
            arr3[k++] = arr2[i];
        }

        Arrays.sort(arr3);

        double median;

        if(arr3.length % 2 == 1)
        {
            median = arr3[arr3.length / 2];
        } else {
            median = (arr3[arr3.length / 2 - 1] + arr3[arr3.length / 2]) / 2.0;
        }

        if(median % 1 == 0)
        {
            System.out.printf("Median of the two sorted arrays: %.0f%n", median);
        } else {
            System.out.println("Median of the two sorted arrays: "+median);
        }
        
        sc.close();
    }
}


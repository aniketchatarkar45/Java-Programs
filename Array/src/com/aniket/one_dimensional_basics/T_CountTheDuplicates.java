package com.aniket.one_dimensional_basics;

import java.util.*;

// Duplicate Count

public class T_CountTheDuplicates
{
    public void main()
    {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        IO.println("Enter size : ");
        int []arr = new int[size];

        for(int i=0; i<arr.length; i++)
        {
        	IO.println("Enter "+(i+1)+" element: ");
            arr[i] = sc.nextInt();
        }

        int duplicate = 0;

        for(int i=0; i<arr.length; i++)
        {
            for(int j=i+1; j<arr.length; j++)
            {
                if(arr[i] == arr[j])
                {
                    duplicate++;
                }
            }
        }

        IO.println("Total number of duplicate elements found in the array is : "+duplicate);
        
        sc.close();
    }
}



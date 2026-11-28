package com.aniket.one_dimensional_basics;

import java.util.*;

public class FF_RemoveDuplicateFromArray {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        IO.println("Enter the size of an Array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];

        for(int i=0; i<arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        int unique = 0;

        for(int i=0; i<arr.length; i++)
        {
            boolean duplicate = false;

            for(int j=0; j<i; j++)
            {
                if(arr[i] == arr[j])
                {
                    duplicate = true;
                    break;
                }
            }

            if(!duplicate)
            {
                unique++;
            }
        }

        int newArr[] = new int[unique];

        int k = 0;

        for(int i=0; i<arr.length; i++)
        {

            boolean duplicate = false;

            for(int j=0; j<i; j++)
            {
                if(arr[i] == arr[j])
                {
                    duplicate = true;
                    break;
                }
            }

            if(!duplicate)
            {
                newArr[k++] = arr[i];
            }
        }
        
        IO.println("Number of Unique digits in array: "+unique);

        IO.print("Updated Array: ");
        for(int ele : newArr)
        {
            IO.print(ele+" ");
        }
        
        sc.close();
    }
}

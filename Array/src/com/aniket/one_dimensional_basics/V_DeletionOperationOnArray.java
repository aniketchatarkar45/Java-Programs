package com.aniket.one_dimensional_basics;

import java.util.*;

public class V_DeletionOperationOnArray
{
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);

        IO.print("Enter the size of array:");
        int size = sc.nextInt();

        IO.print("\nEnter "+size+" elements: ");
        
        int[] arr = new int[size];

        for(int i=0; i<arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        IO.print("Enter the position to delete:");
        int deleteElement = sc.nextInt();

        if(deleteElement < 0 || deleteElement >= arr.length)
        {
            IO.println("Invalid position!");          
        }

        int[] newArr = deleteElementFromArray(arr, deleteElement);
        
        IO.print("The new list is: ");
        for(int ele : newArr)
        {
            IO.print(ele+" ");
        }
        
        sc.close();
    }

    public static int[] deleteElementFromArray(int[] arr, int deleteElement)
    {
        int[] newArr = new int[arr.length-1];

        for(int i=0; i<deleteElement; i++)
        {
            newArr[i] = arr[i];
        }

        for(int i=deleteElement; i<newArr.length; i++)
        {
            newArr[i] = arr[i+1];
        }

        return newArr;
    }
}

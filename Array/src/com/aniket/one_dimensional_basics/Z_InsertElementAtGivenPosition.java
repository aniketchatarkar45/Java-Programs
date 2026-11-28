package com.aniket.one_dimensional_basics;

import java.util.*;

public class Z_InsertElementAtGivenPosition {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        IO.print("Enter the size : ");
        int size = sc.nextInt();

        int []arr = new int[size];

        for(int i=0; i<arr.length; i++) 
        {
        	IO.print("Enter the "+(i+1)+" element: ");
            arr[i] = sc.nextInt();
        }

        IO.print("Enter the element : ");
        int element = sc.nextInt();

        IO.print("Enter position : ");
        int position = sc.nextInt();

        int[] newArr = insertIntoArray(arr, element, position); 
          
        for(int ele : newArr)
        {
            System.out.print(ele+" ");
        }
        
        sc.close();
    }

    public static int[] insertIntoArray(int[] arr, int element, int position)
    {
        int[] newArr = new int[arr.length+1];

        for(int i=0; i<position; i++)
        {
            newArr[i] = arr[i];
        }

        newArr[position] = element;

        for(int i=position+1; i<newArr.length; i++)
        {
            newArr[i] = arr[i-1];
        }

        return newArr;
    }
}


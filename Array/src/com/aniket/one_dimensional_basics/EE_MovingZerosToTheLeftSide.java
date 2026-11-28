package com.aniket.one_dimensional_basics;

import java.util.*; 

public class EE_MovingZerosToTheLeftSide { 
    public static void main(String[] args)  
    { 
        Scanner sc = new Scanner(System.in); 
 
        IO.println("Enter a size of an array: ");
        int n = sc.nextInt(); 
        int arr[] = new int[n]; 
 
        for(int i = 0; i < arr.length; i++) 
        { 
        		IO.println("Enter a "+(i+1)+" element: ");
            arr[i] = sc.nextInt(); 
        } 
 
        int newArr[] = new int[n]; 
 
        int k = 0; 
        
        // First store zero elements 
        for(int i = 0; i < arr.length; i++) 
        { 
            if(arr[i] == 0) 
            { 
                newArr[k] = arr[i]; 
                k++;
            } 
        } 
 
        // First store non-zero elements 
        for(int i = 0; i < arr.length; i++) 
        { 
            if(arr[i] != 0) 
            { 
                newArr[k] = arr[i]; 
                k++;
            } 
        } 
 
        // Remaining positions are automatically 0 
 
        IO.print("After moving zeros to Left side: ");
        for(int ele : newArr) 
        { 
            System.out.print(ele + " "); 
        } 
        
        sc.close();
    } 
}
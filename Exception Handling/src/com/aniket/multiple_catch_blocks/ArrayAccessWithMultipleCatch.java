package com.aniket.multiple_catch_blocks;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ArrayAccessWithMultipleCatch {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        try(sc)  //try-with resources
        {
        		IO.print("Enter size of array : ");
            int size = sc.nextInt();

            int[] arr = new int[size];

            IO.print("Enter "+size+" elements in array : ");
            for(int i=0; i<size; i++)
            {
                arr[i] = sc.nextInt();
            }

            IO.print("Enter index number to fetch: ");
            int target = sc.nextInt();

            IO.println("Element at index "+target+": "+arr[target]);
        }
        catch(InputMismatchException e)
        {
            IO.println("Invalid input type");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            IO.println("Index out of range");
        }
    }
}
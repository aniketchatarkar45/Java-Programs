package com.array_creation_techniques;

import java.util.Arrays;

public class A_byUsingNewKeyword {

	public static void main(String[] args) 
	{
		int arr[] = new int[3];
		
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 30;
		
		IO.println(Arrays.toString(arr));
	}

}

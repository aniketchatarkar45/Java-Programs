package com.aniket.one_dimensional_basics;

import java.util.Arrays;

public class ArrayDemo6 {

	public static void main(String[] args)
	{
		int []values = {10, 20, 30, 40};
		IO.println("Original Array before modification: "+Arrays.toString(values));
		
		int[] newArr = ModifyArrayElement.modifyArr(values);
		IO.println("Array after Modification: "+Arrays.toString(newArr));
		
		IO.println("After modifaction Original value is: ");
		IO.println("Original Array: "+Arrays.toString(values));
	}
}

class ModifyArrayElement 
{
	public static int[] modifyArr(int []arr)
	{
		arr[0] = 100;
		arr[1] = 200;
		
		return arr;
	}
}



package com.aniket.one_dimensional_basics;

public class E_MinimumElementInArray {

	public static void main(String[] args) 
	{
		int []arr = {43, 45, 67, 23, 86};
		
		FindMin.getMinimumValue(arr);
		
		
		//Using for Loop
//		int min = arr[0];
//		
//		for(int i=0; i<arr.length; i++) {
//			for(int j=i+1; j<arr.length; j++) {
//				if(arr[j] < min) {
//					min = arr[j];
//				}
//			}
//		}
//		
//		IO.println("min: "+min);
	}
}

class FindMin 
{
	public static void getMinimumValue(int []arr)
	{
		int min = arr[0];
		
		for(int ele : arr) {
			if(ele < min) {
				min = ele;
			}
		}		
		IO.println("Minimum element: "+min);
	}
}

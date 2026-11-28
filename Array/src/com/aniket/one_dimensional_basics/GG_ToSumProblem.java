package com.aniket.one_dimensional_basics;

public class GG_ToSumProblem {

	public static void main(String[] args) 
	{
		int []arr = {10, 3, 2, 5, 6, 9};
		
		int target = 11;
		
		for(int i=0; i<arr.length; i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(target == arr[i]+arr[j]) {
					IO.println(target+" Found at "+i+" and "+j+" index.");
					return;
				}
			}
		}
	}
}

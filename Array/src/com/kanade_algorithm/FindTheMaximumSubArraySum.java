package com.kanade_algorithm;

public class FindTheMaximumSubArraySum 
{
	public static void main(String[] args) 
	{
		
		int [] nums = {-1, 3, 4, -2};
		
//		int[] nums = {5, 6, -3, 7, -13, 8, -2, 5, -6, 7, -11, 3, 10, -10, -6, -10, 7, 2};
		
		int maxSum = maxSubArraySum(nums);
		IO.println("Maximum length of subArray sum is : "+maxSum);
	}
	
	public static int maxSubArraySum(int[] arr)
	{
		int sum = 0;
		int maxSum = 0;
		
		for(int i=0; i<arr.length; i++) 
		{
			if(arr[i] >= 0)
			{
				sum = sum + arr[i];
			}
			else 
			{
				sum = arr[i];
			}
			
			if(sum > maxSum)
			{
				maxSum = sum;
			}
		}
		
		return maxSum;
	}
}

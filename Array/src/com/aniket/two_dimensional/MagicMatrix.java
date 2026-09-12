package com.aniket.two_dimensional;

//check given matrix is magic matrix or not? [all row and all col sum is equal]


public class MagicMatrix {

	public static void main(String[] args) 
	{
		int arr[][] = {
						{2, 7, 6},
						{9, 5, 1},
						{4, 3, 8}
					  };
		int pd = 0;
		int hd = 0;
		
		boolean flag = true;
		
//		for(int i=0; i<arr.length; i++)
//		{
//			for(int j=0; i<arr.length; j++)
//			{
//				if(i==j)
//				{
//					pd = pd+arr[i][j];
//				}
//			}
//		}
		
		for(int i=0; i<arr.length; i++)
		{
			pd = pd+arr[i][i];	
			hd = hd+arr[i][arr.length-1-i];
		}
		
		if(pd == hd)
		{
			for(int i=0; i<arr.length; i++)
			{ 
				int rsum = 0;
				int csum = 0;
				
				for(int j=0; j<arr.length; j++)
				{
					rsum = rsum + arr[i][j];
					csum = csum + arr[j][i];
				}
				
				if(rsum != pd || csum != hd)
				{
					IO.println("Not a Magic Matrix!!");
					flag = false;
					break;
				}
			}
			
			if(flag)
			{
				IO.println("Magic Matrix!!");
			}
		}
		else
		{
			IO.println("Not a Magic Matrix!!");
		}
	}
}

package com.aniket.pattern_printing;

public class StarLeftAngleTriangle {

	public static void main(String[] args) 
	{
		int num = 5;
		int x = num;
		
		for(int i=1; i<=num; i++)
		{
			for(int j=1; j<=num; j++)
			{
				if(j>=x)
					System.out.printf("%3c", '*');
				else
					System.out.printf("%3c", ' ');
			}
			IO.println();
			x--;
		}
	}
}

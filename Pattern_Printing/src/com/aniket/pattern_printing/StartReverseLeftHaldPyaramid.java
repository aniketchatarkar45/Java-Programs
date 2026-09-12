package com.aniket.pattern_printing;

public class StartReverseLeftHaldPyaramid {

	public static void main(String[] args) 
	{
		int n = 5;
		int x = 1;
		
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++) 
			{
				if(j >= x)
					System.out.printf("%3c", '*');
				else 
					System.out.printf("%3c", ' ');
			}
			IO.println();
			x++;
		}
		
	}
}

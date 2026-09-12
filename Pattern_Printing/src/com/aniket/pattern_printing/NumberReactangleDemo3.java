package com.aniket.pattern_printing;

public class NumberReactangleDemo3 {

	public static void main(String[] args) 
	{
		int count = 0;
		
		for(int i=1; i<=3; i++) {
			for(int j=1; j<=3; j++) {
				IO.print(++count+" ");
			}
			IO.println();
		}
	}
}

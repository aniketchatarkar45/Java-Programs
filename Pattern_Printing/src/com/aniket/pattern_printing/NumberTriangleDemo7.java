package com.aniket.pattern_printing;

public class NumberTriangleDemo7 {

	public static void main(String[] args) 
	{
		for(int i=4; i>=1; i--) {
			for(int j=i; j>=1; j--) {
				IO.print(j+" ");
			}
			IO.println();
		}
	}
}

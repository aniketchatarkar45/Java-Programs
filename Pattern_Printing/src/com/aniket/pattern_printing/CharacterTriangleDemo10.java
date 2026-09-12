package com.aniket.pattern_printing;

public class CharacterTriangleDemo10 {

	public static void main(String[] args) 
	{
		for(int i=1; i<=4; i++) {
			
			char ch = 'A';  //reset the value.
			
			for(int j=1; j<=i; j++) {
				IO.print(ch+" ");
				ch++;
			}
			IO.println();
		}
	}
}

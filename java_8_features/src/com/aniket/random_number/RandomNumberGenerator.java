package com.aniket.random_number;

import java.util.Random;

public class RandomNumberGenerator {

	public static void main(String[] args) 
	{
		Random r1 = new Random();
		
		int radomNumber = r1.nextInt(10);   //generate between (0 - 9)
		
		IO.println("Number Generated: "+radomNumber);
	}
}

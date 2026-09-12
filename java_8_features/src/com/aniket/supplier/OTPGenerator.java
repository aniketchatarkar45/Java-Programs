package com.aniket.supplier;

import java.util.Random;
import java.util.function.Supplier;

public class OTPGenerator 
{
	public static void main(String[] args) 
	{
		String digits = "1234567890";
		
		Supplier<String> oneTimePassword = () ->
		{
			String OTP = "";
			
			Random r2 = new Random();
			
			for(int i=0; i<6; i++)
			{
				int index = r2.nextInt(digits.length());
				
				OTP = OTP + digits.charAt(index);
			}
			
			return OTP;
		};
		
		IO.println("Generated OTP IS: "+oneTimePassword.get());
	}
}

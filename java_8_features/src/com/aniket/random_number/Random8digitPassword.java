package com.aniket.random_number;

import java.util.Random;
import java.util.function.Supplier;

public class Random8digitPassword
{
	public static void main(String[] args)
	{
		String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";  //26
		String lower = "abcdefghijklmnopqrstuvwxyz";  //26
		String number = "0123456789";  //10
		String symbol = "!@#$%^&_";    //8
		
		String totalChars = upper + lower + number + symbol;
		
		Supplier<String> pwdGen = () ->	
		{
			String pwd = "";
			
			Random r1 = new Random();
			
			for(int i=1; i<=8; i++)
			{
				int index = r1.nextInt(totalChars.length());
				pwd = pwd + totalChars.charAt(index);
			}
			
			return pwd;
		};
		
		IO.println("Password Genereated: "+pwdGen.get());
	}
}

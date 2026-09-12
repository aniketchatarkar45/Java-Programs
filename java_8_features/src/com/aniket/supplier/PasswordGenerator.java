package com.aniket.supplier;

import java.util.Random;
import java.util.function.Supplier;

public class PasswordGenerator 
{
	public static void main(String[] args)
	{
		

		 String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		 String lower = "abcdefghijklmnopqrstuvwxyz";
		 String digits = "0123456789";
		 String special = "@#$%!&*";
		 
		 String total = upper + lower + digits + special;
		 
		 
		 Supplier<String> password = () ->
		 {
			 String pwd = "";
			 
			 Random r1 = new Random();
			 
			 for(int i=0; i<8; i++)
			 {
				 int index = r1.nextInt(total.length());
				 pwd = pwd + total.charAt(index);
			 } 
			 
			 return pwd;
		 };
		 
		 IO.println("Generated Password: "+password.get());
	}
}

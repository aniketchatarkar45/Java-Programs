package a_com.basics;

import java.io.FileInputStream;
import java.io.InputStream;

// How many ways we can put the String object into SCP area :

public class SCP_storage {

	public static void main(String[] args) 
	{
		String s1 = "James Gosling";
		String s2 = new String("James Gosling").intern();
		String s3 = String.valueOf("James Gosling");
		String s4 = "James" + " Gosling";

		System.out.println(s1 == s2); //true
		System.out.println(s1 == s3); //true
		System.out.println(s1 == s4); //true
		
		
	}
}

package e_com.methods_of_string_class;

/*
public int countTokens() : Will provide number of Tokens
public boolean hasMoreTokens() : Will verify token is available or not
public String nextToken() : Will provide the token in String format
 */

import java.util.StringTokenizer;

public class M_StringTockenizer_class_methods {

	public static void main(String[] args) 
	{
		String s1 = "Hyderabad is a nice city";

		StringTokenizer st = new StringTokenizer(s1, " ");

		IO.println("Total number of String tokens are :"+st.countTokens());

		while(st.hasMoreTokens())
		{
			IO.println(st.nextToken());
		}
	}

}

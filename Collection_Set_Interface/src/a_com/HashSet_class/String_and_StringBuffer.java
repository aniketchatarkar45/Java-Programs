package a_com.HashSet_class;

import java.util.HashSet;
import java.util.Set;

public class String_and_StringBuffer
{
	public static void main(String[] args)
	{
		Set<String> setString = new HashSet<>();
		
		setString.add(new String("Java"));
		setString.add(new String("Java"));
		IO.println(setString.size());      //1

		IO.println("------------------");
		
		Set<StringBuffer> setBuffer = new HashSet<>();
		
		setBuffer.add(new StringBuffer("Java"));
		setBuffer.add(new StringBuffer("Java"));
		IO.println(setBuffer.size());      //2	
	}
}

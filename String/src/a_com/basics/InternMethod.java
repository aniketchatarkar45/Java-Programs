package a_com.basics;

public class InternMethod {

	public static void main(String[] args)
	{
		String s1 = "Java";
		String s2 = new String("Java");

		s2 = s2.intern();

		IO.println(s1 == s2);//true
	}
}

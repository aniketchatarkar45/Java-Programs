package e_com.methods_of_string_class;

// It is used to extract a character based on the index position.

public class A_CharAt_method {

	public static void main(String[] args) 
	{
		String str = "Indore";
		IO.println(str.charAt(0));
		IO.println(str.charAt(1));

		char ch = str.charAt(2);
		IO.println(ch);
	}

}

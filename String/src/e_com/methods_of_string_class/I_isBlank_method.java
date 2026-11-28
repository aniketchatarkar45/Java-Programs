package e_com.methods_of_string_class;

// It is used to verify whether a String is empty or contains only whitespace characters.

public class I_isBlank_method {

	public static void main(String[] args) 
	{
		String s1 = "";
		String s2 = " ";
		String s3 = "\n\t";
		String s4 = "Hello";

		System.out.println(s1.isBlank()); // true
		System.out.println(s2.isBlank()); // true
		System.out.println(s3.isBlank()); // true
		System.out.println(s4.isBlank()); // false
	}

}

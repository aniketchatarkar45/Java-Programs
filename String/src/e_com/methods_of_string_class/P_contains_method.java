package e_com.methods_of_string_class;

// It is used to check whether a particular sequence Of characters (substring) exists in a given string or not.

public class P_contains_method {

	public static void main(String[] args)
	{
		String str = "Welcome to Java Programming";

		System.out.println(str.contains("Java"));    // true
		System.out.println(str.contains("Python"));  // false
		System.out.println(str.contains("java"));    // false (case-sensitive)

	}

}

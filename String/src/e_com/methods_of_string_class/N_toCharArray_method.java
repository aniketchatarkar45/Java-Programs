package e_com.methods_of_string_class;

// It is used to convert the given string into a sequence of characters. The returned array length is equal to the length of the string.

public class N_toCharArray_method {

	public static void main(String[] args)
	{
		String str = "Java technology";
		char ch [] = str.toCharArray();

		for(char c : ch)
		{
			System.out.print(c+" ");
		}

		System.out.println();

	}

}

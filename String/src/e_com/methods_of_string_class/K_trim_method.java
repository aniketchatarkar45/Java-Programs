package e_com.methods_of_string_class;

// It is used to remove the white spaces from the begning (heading) and end (trailing) from the String.

public class K_trim_method {

	public static void main(String[] args) 
	{
		String s1 = "       Data     ";
		IO.println(s1+" base ");    //      Data    base

		String s2 = " Welcome to Java ";
		IO.println(s2.trim()+" technology"); //Welcome to Java technology
	}
}

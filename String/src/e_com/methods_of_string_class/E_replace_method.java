package e_com.methods_of_string_class;

public class E_replace_method {

	public static void main(String[] args) 
	{
		String s1 = "ababababab";
		IO.println("Original String :"+s1);

		String s2 = s1.replace('b','B');
		IO.println("After replacing :"+s2);

		String s3 = "Manager";
		IO.println(s3.replace("Man","Dam"));
	}
}

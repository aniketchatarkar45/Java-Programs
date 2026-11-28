package e_com.methods_of_string_class;

// It is used to concatenate two Strings. This can be also done by using concatenation operator '+'.

public class B_concat_method {

	public static void main(String[] args) 
	{
		String s1 = "Data";
		String s2 = "base";

		String str = s1.concat(s2);
		IO.println(str);

		IO.println("Naresh".concat(" Technology"));

		String s3 = "Tata";
		String s4 = "Nagar";
		String s5 = s3 + s4;
		IO.println(s5);
	}

}

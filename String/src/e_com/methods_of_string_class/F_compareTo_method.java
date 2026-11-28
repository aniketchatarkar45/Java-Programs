package e_com.methods_of_string_class;

public class F_compareTo_method {

	public static void main(String[] args) 
	{
		String s1 = "A";
		String s2 = "A";

		int compareValue = s1.compareTo(s2); //65 - 65 = 0
		IO.println(compareValue);

		String s3 = "Sachin";
		String s4 = "Ratan";

		IO.println(s3.compareTo(s4)); //S > R    // PQRS

		String s5 = "Raj";
		String s6 = "Rahul";
		IO.println(s6.compareTo(s5)); //j > h
	}

}

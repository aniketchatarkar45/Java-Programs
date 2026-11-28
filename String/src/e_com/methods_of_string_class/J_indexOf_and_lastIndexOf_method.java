package e_com.methods_of_string_class;

public class J_indexOf_and_lastIndexOf_method {

	public static void main(String[] args) 
	{
		String str = "India is my country is and It is in Asia";
		int firstOccurance = str.indexOf("is");
		IO.println(firstOccurance);

		int lastOccurance = str.lastIndexOf("is");
		IO.println(lastOccurance);
	}

}

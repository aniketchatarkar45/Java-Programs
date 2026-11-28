package e_com.methods_of_string_class;

// It is used to split or break the given String based on specified Criteria (regex). return type is String[]

public class L_split_method {

	public static void main(String[] args) 
	{
		String s1 = "Hyderabad is a nice city";
		String []words = s1.split(" ");

		for(String word : words)
		{
			IO.println(word);
		}

		IO.println("==========================");
		
		s1 = "Hyderabad is a nice city";
		
		words = s1.split("e");

		for(String word : words)
		{
			IO.println(word);
		}
	}
}

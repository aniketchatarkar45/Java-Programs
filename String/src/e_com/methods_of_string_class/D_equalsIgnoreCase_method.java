package e_com.methods_of_string_class;

public class D_equalsIgnoreCase_method {

	public static void main(String[] args) 
	{
		String username = "Ravi";

		if(username.equalsIgnoreCase("rAvi"))
		{
			System.out.println("Welcome User !!!! ");
		}
		else {
			System.out.println("Sorry! wrong username /Password");
		}

	}

}

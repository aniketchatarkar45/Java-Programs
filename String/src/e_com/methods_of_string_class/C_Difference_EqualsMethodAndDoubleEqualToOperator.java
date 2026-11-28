package e_com.methods_of_string_class;

public class C_Difference_EqualsMethodAndDoubleEqualToOperator {

	public static void main(String[] args) 
	{
		String s1 = "Java";
		String s2 = new String("Java");
		IO.println(s1 == s2); //false

		IO.println(s1.equals(s2)); //true
		IO.println(s1.hashCode()+" : "+s2.hashCode());

	}

}

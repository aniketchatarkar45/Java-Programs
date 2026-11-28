package e_com.methods_of_string_class;

// It is used to verify whether a String is empty or not.

public class H_isEmpty_method {

	public static void main(String[] args) {
		
		String str1 = "Java by James Gosling";
		String str2 = "";
		String str3 = " ";

		System.out.println(str1.isEmpty());  //false
		System.out.println(str2.isEmpty());  //true
		System.out.println(str3.isEmpty());  //false
	}

}

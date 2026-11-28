package e_com.methods_of_string_class;

// The main purpose of this method to extract the part of the existing String based on the index position. startIndex is inclusive where as endIndex is exclusive.

public class G_subString_method {

	public static void main(String[] args) 
	{
		String str = "IndoreCity";
		IO.println(str.substring(2));    //doreCity
		IO.println(str.substring(2,7));  //doreC
		IO.println(str.substring(4,4));  //Will not print anything
		//IO.println(str.substring(4,2)); //StringIndexOutOfBoundsException
//		IO.println(str.substring(-3,8));  //StringIndexOutOfBoundsException
	}

}

package e_com.PolymorphismWithArray;

import java.util.Arrays;

public class BackwordCompability {

	public static void main(String[] args)
	{
		/*ArrayList<String> al = new ArrayList<String>0; [compile time ]
		ArrayList al = new ArrayList(); [Runtime, Type Erasure]
		al.add(true); */ //[Backwad Compatibility]

		Object []obj = new String[3]; //valid with Array
		obj[0] = "Ravi";
		obj[1] = "hyd";
		obj[2] = 90; //java.lang.ArrayStoreException
		System.out.println(Arrays.toString(obj));
	}
}

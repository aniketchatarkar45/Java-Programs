package a_com.collection_methods;

import java.util.Vector;

public class RetainAll_method {

	public static void main(String[] args) 
	{
		Vector v1 = new Vector();
		v1.add("Aniket");
		v1.add(101);
		v1.add(68000.90);
		
		Vector v2 = new Vector();
		v2.add("Gokul");
		v2.add(101);
		v2.add(68000.90);
		
		v1.retainAll(v2);  //retain common elements.
		
		IO.println(v1);
	}

}

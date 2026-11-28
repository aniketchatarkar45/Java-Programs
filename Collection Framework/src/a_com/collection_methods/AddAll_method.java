package a_com.collection_methods;

import java.util.Collection;
import java.util.Vector;

public class AddAll_method {

	public static void main(String[] args)
	{
		Collection coll1 = new Vector();
		coll1.add("Aniket");
		coll1.add(101);
		coll1.add(68000.90);
		
		Collection coll2 = new Vector();
		coll2.add("Gokul");
		coll2.add(102);
		coll2.add(69000.90);
		
		coll1.addAll(coll2);    //Merging two collections
		
		IO.println(coll1);
		
	}

}

package a_com.collection_methods;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Vector;

public class RemoveAll_method {

	public static void main(String[] args) 
	{
		Collection coll = new ArrayList();
		coll.add("Aniket");
		coll.add(101);
		coll.add(68000.90);
		
		Collection coll1 = new Vector();
		coll1.add("Gokul");
		coll1.add(101);
		coll1.add(68000.90);
		
		coll.removeAll(coll1);  //removeAll() removes elements from one collection that are present in another collection.
		
		IO.println(coll);
	}
}

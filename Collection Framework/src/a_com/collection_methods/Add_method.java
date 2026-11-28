package a_com.collection_methods;

import java.util.Collection;
import java.util.Vector;

public class Add_method
{

	public static void main(String[] args) 
	{
		Collection<Integer> coll = new Vector<>();
		
		coll.add(10);
		coll.add(20);
		coll.add(30);
		
		IO.println(coll);
	}
}

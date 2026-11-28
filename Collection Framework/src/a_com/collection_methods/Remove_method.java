package a_com.collection_methods;

import java.util.ArrayList;
import java.util.Collection;

public class Remove_method {

	public static void main(String[] args)
	{
		Collection<Integer> coll = new ArrayList<>();

        coll.add(10);
        coll.add(20);
        coll.add(30);
        coll.add(40);

        System.out.println("Before: " + coll);

        boolean result = coll.remove(30);

        System.out.println("Result: " + result);
        System.out.println("After: " + coll);
	}
}

package c_com.MixingGenericWithNonGeneric;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 Note :- In the above program the compiler will NOT generate any warning message because even though we are assigning
type safe List of Integer Object to unsafe or raw type List Object but this List Object (Unsafe object) is not inserting
anything new in the collection so there is no risk to the caller.
 */

class UnknownClass
{
	public int addValues(List list) //generic to raw type
	{
		Iterator it = list.iterator();
		int total = 0;
		
		while (it.hasNext())
		{
			int i = ((Integer)it.next());
			total += i;
		}
		
		return total;     //total = 15
	}
}

public class AssigningGenericToRaw_withoutInsertion {

	public static void main(String[] args) 
	{
		List<Integer> myList = new ArrayList<>();
		myList.add(4);
		myList.add(6);
		myList.add(5);

		UnknownClass u = new UnknownClass();
		int total = u.addValues(myList);
		
		System.out.println("The sum of Integer Object is :"+total);
	}
}

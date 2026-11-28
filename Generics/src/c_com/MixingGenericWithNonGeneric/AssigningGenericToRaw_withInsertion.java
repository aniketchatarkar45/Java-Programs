package c_com.MixingGenericWithNonGeneric;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class UnknownClass1
{
	public int addValues(List list) //generic to raw type
	{
		list.add(5);                    //Adding object by raw type, Compiler will give warning [Type Erasure]
		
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

public class AssigningGenericToRaw_withInsertion {

	public static void main(String[] args) 
	{
		List<Integer> myList = new ArrayList<>();
		myList.add(4);
		myList.add(6);

		UnknownClass1 u = new UnknownClass1();
		int total = u.addValues(myList);
		
		System.out.println("The sum of Integer Object is :"+total);
	}
}
package a_com.Vector_class;

import java.util.Collections;
import java.util.Vector;

public class SortUsingComparator {

	public static void main(String[] args)
	{
		Vector<Integer> listOfNumber = new Vector<>();
		listOfNumber.add(67);
		listOfNumber.add(34);
		listOfNumber.add(99);
		listOfNumber.add(12);
		listOfNumber.add(29);

		IO.println("Original Data :"+listOfNumber);

		Collections.sort(listOfNumber);
		IO.println("Ascending Order :"+listOfNumber);

		Collections.sort(listOfNumber, (i1,i2)-> i2.compareTo(i1));
		IO.println("Descending Order :"+listOfNumber);

		IO.println("Min element is :"+Collections.min(listOfNumber));
		IO.println("Max element is :"+Collections.max(listOfNumber));
	}
}

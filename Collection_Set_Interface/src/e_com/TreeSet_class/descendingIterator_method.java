package e_com.TreeSet_class;

import java.util.Iterator;
import java.util.TreeSet;

public class descendingIterator_method {

	public static void main(String[] args) 
	{
		TreeSet<String> ts2= new TreeSet<>();
		ts2.add("Mango");
		ts2.add("Grapes");
		ts2.add("Apple");
		ts2.add("Orange");

		IO.println("In ascending Order :");  //by-default Ascending order
		ts2.forEach(IO::println);

		IO.println("In descending Order :");

		Iterator<String> descendingIterator = ts2.descendingIterator();
		descendingIterator.forEachRemaining(IO::println);

		IO.print(ts2);
	}
}

package e_com.TreeSet_class;

import java.util.TreeSet;

public class StringBuilder_StringBuffer {

	public static void main(String[] args) 
	{
		TreeSet<StringBuffer> ts1 = new TreeSet<>();  //StringBuffer and Builder Implementing from Comparator and Comparable
		ts1.add(new StringBuffer("B"));
		ts1.add(new StringBuffer("A"));
		ts1.add(new StringBuffer("C"));

		IO.println(ts1);

		TreeSet<StringBuilder> ts2 = new TreeSet<>((sb1, sb2)-> sb2.compareTo(sb1));
		ts2.add(new StringBuilder("B"));
		ts2.add(new StringBuilder("A"));
		ts2.add(new StringBuilder("C"));

		IO.println(ts2);
	}
}

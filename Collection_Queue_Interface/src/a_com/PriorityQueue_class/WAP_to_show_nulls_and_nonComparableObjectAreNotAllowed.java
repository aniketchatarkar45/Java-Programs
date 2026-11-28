package a_com.PriorityQueue_class;

import java.util.PriorityQueue;

public class WAP_to_show_nulls_and_nonComparableObjectAreNotAllowed {

	public static void main(String[] args) 
	{ 
		PriorityQueue<Object> pq = new PriorityQueue<>();   //PriorityQueue uses a binary min-heap, not a fully sorted array.
		pq.add("Orange");
		pq.add("Apple");
		pq.add("Mango");
		pq.add("Guava");
		pq.add("Grapes");

		//pq.add(null); //Invalid [NPE]
		//pq.add(23);   //Invalid [ClassCastException]
		IO.println(pq);
	}
}

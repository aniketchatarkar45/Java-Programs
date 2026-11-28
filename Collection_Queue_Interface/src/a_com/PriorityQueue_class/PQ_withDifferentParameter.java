package a_com.PriorityQueue_class;

import java.util.Collections;
import java.util.PriorityQueue;

public class PQ_withDifferentParameter {

	public static void main(String[] args) 
	{
		PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); //reverseOrder() returns Comparator

		maxHeap.add(15); //5 15 25
		maxHeap.add(5);
		maxHeap.add(25);

		while(!maxHeap.isEmpty())
		{
			IO.println(maxHeap.poll());   //poll() -> it will fetch head element and delete that element from queue.
		}
		
		IO.print(maxHeap.isEmpty());  //true
	}
}

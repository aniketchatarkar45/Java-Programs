package a_com.PriorityQueue_class;

import java.util.PriorityQueue;

record Task(String name, Integer priority)
{
	
}

public class Comparator_as_parameter {

	public static void main(String[] args) 
	{                                           //It will sort based on priority.
		PriorityQueue<Task> taskQueue = new PriorityQueue<>((t1, t2)->t1.priority().compareTo(t2.priority()));

		taskQueue.offer(new Task("Submit report", 4));    //offer() and add() works similar.
		taskQueue.add(new Task("Find Bug", 2));
		taskQueue.add(new Task("Write Program", 1));
		taskQueue.add(new Task("Execute Program", 3));

		while (!taskQueue.isEmpty())
		{
			IO.println("Executing: "+ taskQueue.poll());  //poll() -> fetch and delete
		}
	}
}

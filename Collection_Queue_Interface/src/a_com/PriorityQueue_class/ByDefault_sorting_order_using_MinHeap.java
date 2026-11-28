package a_com.PriorityQueue_class;

import java.util.PriorityQueue;
import java.util.Scanner;

public class ByDefault_sorting_order_using_MinHeap {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		PriorityQueue<Integer> pq = new PriorityQueue<>(); // Min-Heap by default
		int choice;
		
		do 
		{
			System.out.println("\n === PriorityQueue Menu === ");
			System.out.println("1. Insert element");
			System.out.println("2. Remove head element (poll)");
			System.out.println("3. View head element (peek)");
			System.out.println("4. Display PriorityQueue");
			System.out.println("5. Exit");
			System.out.print("Enter your choice: ");
			choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
				case 1 -> 
				{
					System.out.print("Enter element to insert: ");
					int val = Integer.parseInt(sc.nextLine());
					pq.add(val);
					System.out.println(val +" inserted.");
				}
				
				case 2->
				{
					if (pq.isEmpty()) {
						System.out.println("PriorityQueue is empty!");
					}
					else {
						System.out.println("Removed: "+ pq.poll());
					}
				}

				case 3->
				{
					if (pq.isEmpty()) {
						System.out.println("PriorityQueue is empty!");
					} 
					else {
						System.out.println("Head element: "+ pq.peek());
					}
				}
				
				case 4 -> IO.println("Priority Queue : "+pq);
				
				case 5 -> IO.println("Exiting...");
				
				default -> IO.println("Invalid Choice!!");
			}
		}
		while(choice != 5);
		
		sc.close();
	}
}

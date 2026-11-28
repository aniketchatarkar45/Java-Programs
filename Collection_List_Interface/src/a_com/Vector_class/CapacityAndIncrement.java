package a_com.Vector_class;

import java.util.Vector;

public class CapacityAndIncrement {

	public static void main(String[] args) 
	{
		Vector<Integer> listOfNumber = new Vector<>(100, 20);
		IO.println("Initial Capacity is :"+listOfNumber.capacity());

		for(int i=0; i<100; i++)
		{
			listOfNumber.add(i);
		}
		
		IO.println("After adding 100 elements :");
		IO.println("Size is :"+listOfNumber.size());  //100
		IO.println("Capacity is :"+listOfNumber.capacity());  //100

		listOfNumber.add(999);
		IO.println("After adding 999 element :");  
		IO.println("Size is :"+listOfNumber.size());      //101
		IO.println("Capacity is :"+listOfNumber.capacity());  //120
	}
}

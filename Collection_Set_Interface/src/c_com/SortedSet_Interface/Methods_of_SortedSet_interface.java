package c_com.SortedSet_Interface;

import java.util.SortedSet;
import java.util.TreeSet;

public class Methods_of_SortedSet_interface 
{
	public static void main(String []args)
	{
		SortedSet<Integer> times = new TreeSet<>();
		times.add(1205);
		times.add(1505);
		times.add(1545);
		times.add(1600);
		times.add(1830);
		times.add(2010);
		times.add(2100);

		IO.println("HeadSet Values are :"+times.headSet(1600));

		IO.println("TailSet Values are :"+times.tailSet(1600));

		SortedSet<Integer> sub = new TreeSet<>();

		sub = times.subSet(1545, 2010);
		
		IO.println("Subset Values are :"+sub); //1545 1600 1830

		IO.println("Sub set first value is :"+sub.first());
		IO.println("Sub set last value is :"+sub.last());
	}
}

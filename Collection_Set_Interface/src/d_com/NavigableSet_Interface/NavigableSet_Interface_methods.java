package d_com.NavigableSet_Interface;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSet_Interface_methods {

	public static void main(String[] args) 
	{
		NavigableSet<Integer> ns = new TreeSet<>();
		ns.add(1);
		ns.add(2);
		ns.add(3);
		ns.add(4);
		ns.add(5);
		ns.add(6);

		IO.println("lower(3):"+ ns.lower(3)); //Just below than the specified element or null
		IO.println("higher(3): "+ ns.higher(3)); //Just greater than specified element or null

		IO.println("floor(3): "+ ns.floor(3)); //Equal less or null
		IO.println("ceiling(3): "+ ns.ceiling(3)); //Equal or greater or null
	}

}

package b_com.LinkedHashSet_class;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo1 {

	public static void main(String[] args) 
	{
		LinkedHashSet<String> lhs = new LinkedHashSet<>();
		lhs.add("Ravi");
		lhs.add("Vijay");
		lhs.add("Ravi");
		lhs.add("Ajay");
		lhs.add("Pawan");
		lhs.add("Shiva");
		lhs.add(null);
		lhs.add("Ganesh");
		lhs.forEach(str -> System.out.println(str));
	}
}

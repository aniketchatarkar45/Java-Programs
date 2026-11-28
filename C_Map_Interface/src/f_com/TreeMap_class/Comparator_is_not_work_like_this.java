package f_com.TreeMap_class;

import java.util.Comparator;
import java.util.TreeMap;

record Product1(Integer id, String name) implements Comparator<Product1>
{

	@Override
	public int compare(Product1 o1, Product1 o2) 
	{
		return Integer.compare(o1.id(), o2.id());		
	}
}

public class Comparator_is_not_work_like_this
{
	public static void main(String[] args) 
	{
		TreeMap<Product1, String> map = new TreeMap<>();
		map.put (new Product1(222, "Mobile"), "Hyderabad");   //java.lang.ClassCastException
		map.put(new Product1(111, "Laptop"), "Chennai");
		map.put(new Product1(333, "Camera"), "Pune");

		map.forEach((k,v)-> IO.println(k+" : "+v));
	}
}

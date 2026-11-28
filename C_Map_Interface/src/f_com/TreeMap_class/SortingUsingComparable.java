package f_com.TreeMap_class;

import java.util.TreeMap;

record Product(Integer id, String name) implements Comparable<Product>
{
	@Override
	public int compareTo(Product other) 
	{
		return this.name().compareTo(other.name());
	}
}

public class SortingUsingComparable
{
	public static void main(String[] args) 
	{
		TreeMap<Product, String> map = new TreeMap<>();
		map.put (new Product(222, "Mobile"), "Hyderabad");
		map.put(new Product(111, "Laptop"), "Chennai");
		map.put(new Product(333, "Camera"), "Pune");

		map.forEach((k,v)-> IO.println(k+" : "+v));
	}
}

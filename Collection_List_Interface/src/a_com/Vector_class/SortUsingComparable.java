package a_com.Vector_class;

import java.util.Collections;
import java.util.Vector;

record Product(Integer id, String name, Double price) implements Comparable<Product>
{
	@Override
	public int compareTo(Product p2) 
	{
		return Integer.compare(this.id(), p2.id());
	}
}

public class SortUsingComparable 
{
	public static void main(String []args)
	{
		Vector<Product> listOfProducts = new Vector<>();
		listOfProducts.add(new Product(333, "Laptop", 983456D));
		listOfProducts.add(new Product(222, "Camera", 24456D));
		listOfProducts.add(new Product(111, "Mobile", 433456D));

		IO.println("Original Data :");
		for(Product product : listOfProducts)
		{
			IO.println(product);
		}
		
		IO.println("Sorting the Product Object Based on the Id :");
		Collections.sort(listOfProducts);

		for(Product product : listOfProducts)
		{
			IO.println(product);
		}
	}

}

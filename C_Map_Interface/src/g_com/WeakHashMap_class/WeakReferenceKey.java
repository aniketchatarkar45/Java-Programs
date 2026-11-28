package g_com.WeakHashMap_class;

import java.util.WeakHashMap;

record Product(Integer id, String name, Double price)
{
	@Override
	public void finalize()
	{
		IO.println("Product Object is eligible for GC");
	}
}

public class WeakReferenceKey {

	public static void main(String[] args) 
	{
		Product p1 = new Product(111, "Camera", 27000D);
		
		WeakHashMap<Product, String> map = new WeakHashMap<>();
		map.put(p1, "Hyderabad");
		
		IO.println(map);
		
		p1 = null;
		
		System.gc();
		
		try 
		{
			Thread.sleep(7000);
		}
		catch(InterruptedException e)
		{
			IO.println(e);
		}
		
		IO.println(map);
		IO.println(p1);
	}
}

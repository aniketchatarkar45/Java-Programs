package a_com.HashMap_class;


import java.util.HashMap;

record Product(Integer id, String name)
{
	
}

public class Record_is_came
{
	public static void main(String[] args)
	{
		Product p1 = new Product(111, "Camera");
		Product p2 = new Product(111, "Camera");
	
		HashMap<Product,String> map = new HashMap<>();
		map.put(p1, "Hyderabad");
		map.put(p2, "Pune");
		
		IO.println(p1.equals(p2)); //true
		IO.println(map.size());    //1
		IO.println(map);           //{Product[id=111, name=Camera]=Pune}
	}
}
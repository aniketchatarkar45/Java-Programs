package e_com.Hashtable_class;

import java.util.Hashtable;
import java.util.Map;

public class WorkingNatureOf_Hashtable_class {

	public static void main(String[] args) 
	{
		Hashtable<Integer,String> map = new Hashtable<>();
		map.put(1, "Java");
		map.put(2, "is");
		map.put(3, "best");
		map.put(4,"language");

		//map.put(5,null); //NPE

		IO.println(map);

		IO.println("..................");
		
		for(Map.Entry m : map.entrySet())
		{
			IO.println(m.getKey()+"="+m.getValue());
		}
	}
}

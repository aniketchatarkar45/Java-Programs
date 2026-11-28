package f_com.TreeMap_class;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.TreeMap;

public class IteratorDemo {

	public static void main(String[] args) 
	{
		TreeMap<String,Object> map =new TreeMap<>();
		map.put("one","1");
		map.put("two",null);
		map.put("three","3");
		map.put("four",4);

		displayMap(map);
		
		map.forEach((k, v) -> IO.println("Key = "+k+", Value = "+v));
	}
	
	static void displayMap(TreeMap<String, Object> map)
	{
		Iterator<Entry<String, Object>> itr = map.entrySet().iterator();
		itr.forEachRemaining(IO::println);
	}
}

package a_com.HashMap_class;

import java.util.HashMap;

public class computeIfPresent_method_demo1 {

	public static void main(String[] args) 
	{
		HashMap<String, Integer> map = new HashMap<>();

		map.put("Java", 10);
		map.put ("Python", 9);
		map.put("React", 5);
		map.put("HTML", 7);

		map.computeIfPresent("Java", (key, value) -> value + 5);
		map.computeIfPresent("CSS", (key, value) -> value + 5);
		map.computeIfPresent("HTML", (k,v) -> k.length() * v);
		map.computeIfPresent("React", (k,v) -> null);
		map.computeIfPresent(null, (k,v) -> k.length());

		IO.println(map);
	}
}

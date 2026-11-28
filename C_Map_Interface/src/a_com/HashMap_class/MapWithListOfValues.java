package a_com.HashMap_class;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MapWithListOfValues {

	public static void main(String[] args) 
	{
		HashMap<String,List<String>> studentMap = new HashMap<>();

		studentMap.computeIfAbsent("Java", key -> new ArrayList<String>()).add("Raj");
		studentMap.computeIfAbsent("Java", key -> new ArrayList<String>()).add("Priya");

		studentMap.computeIfAbsent("Python", key -> new ArrayList<String>()).add("Alen");
		studentMap.computeIfAbsent("Python", key -> new ArrayList<String>()).add("Scott");

		IO.println("Original Students :"+studentMap);

		studentMap.computeIfPresent("Java", (key, value)->
		{
			value.add("Ravi");
			return value;
		});

		studentMap.computeIfPresent("Python", (k,v)->
		{
			v.add("Smith");
			return v;
		});

		IO.println("Newly added Students :"+studentMap);
	}
}

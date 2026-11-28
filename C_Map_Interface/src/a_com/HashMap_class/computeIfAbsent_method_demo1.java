package a_com.HashMap_class;

import java.util.HashMap;

public class computeIfAbsent_method_demo1 {

	public static void main(String[] args) 
	{
		HashMap<String, Integer> fruits = new HashMap<>();
		fruits.computeIfAbsent("Apple", key -> 10);   
		fruits.computeIfAbsent("Apple", key -> 20);
		fruits.computeIfAbsent("Grapes", key -> key.length());
		fruits.computeIfAbsent("Kiwi", key -> key.length()+5);
		fruits.computeIfAbsent(null, key -> 100);
		fruits.computeIfAbsent("Mango", key -> null);

		IO.println(fruits);  //{null=100, Apple=10, Kiwi=9, Grapes=6}
	}

}

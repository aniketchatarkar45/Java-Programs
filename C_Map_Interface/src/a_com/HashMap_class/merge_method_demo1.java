package a_com.HashMap_class;

import java.util.HashMap;

public class merge_method_demo1 {

	public static void main(String[] args) 
	{
		HashMap<String,Integer> map = new HashMap<>();
		map.merge("Pen", 10, (value1, value2) -> value1 + value2);  //"Pen" not present in the map -> map = {Pen=10}
		map.merge(null, 20, (v1, v2) -> v1 + v2);                   //map = {null=20}
		map.merge("Pencil", 30, (val1, val2) -> null);              //If key is not present and Function returns null then key will be inserted. Pencil is not present as a key then It will be inserted.
		IO.print(map);                                              //{null=20, Pen=10, Pencil=30}

		HashMap<String,Integer> books = new HashMap<>();
		books.computeIfAbsent("Java", key -> 15);
		books.computeIfAbsent("HTML", key -> 25);

		books.merge("Java", 3, (oldValue, newValue)-> oldValue + newValue);     //Java was 15 -> 15+3=18 -> map = {Java=15}
		books.merge("HTML", 5, (oldValue, newValue)-> oldValue - newValue);     //HTML was 25 -> 25-5=20 -> map = {HTML=20}
		books.merge("Adv Java", 12,(oldValue, newValue)-> oldValue + newValue); //Adv Java not present in the map -> map = {Adv Java=12}

		IO.println(books);                                                      //{Java=18, Adv Java=12, HTML=20}
	}
}
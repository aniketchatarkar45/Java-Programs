package a_com.HashMap_class;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

//BiConsumer, keySet()+loop get(), getOrDefault(),
//containsKey(), containsValue(), entrySet().iterator

public class RetrievalHashMap {
    public static void main(String[] args) 
    {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Vanilla");
        map.put(2, "Butterscotch");
        map.put(3, "Chocolate");
        map.put(4, "Cotton Candy");

        IO.println("By using toString() Method:");
        IO.println(map);

        IO.println("By using forEach() method:");
        map.forEach((key, value) -> IO.println("Key is: " + key + ", Value is: " + value));

        IO.println("Printing all the keys:");
        for (Integer key : map.keySet()) {
            IO.println(key);
        }

        Integer key = Integer.valueOf(IO.readln("Enter your key: "));
        String value = map.get(key);

        if (value != null) {
            IO.println("Value of the key " + key + " is: " + value);
        }
        else {
            IO.println("Value is null");
        }

        key = Integer.valueOf(IO.readln("Enter your key: "));
        value = map.getOrDefault(key, "Key " + key + " is not available");
        IO.println("Value of the key " + key + " is: " + value);

        IO.println("Is key 4 available: " + map.containsKey(4));
        IO.println("Is value Vanilla available: " + map.containsValue("Vanilla"));

        IO.println("Retrieving the value through entrySet():");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            IO.println("Key is: " + entry.getKey());
            IO.println("Value is: " + entry.getValue());
        }

        IO.println("Retrieving the value through iterator():");
        Iterator<Map.Entry<Integer, String>> iterator = map.entrySet().iterator();

        iterator.forEachRemaining(IO::println);
    }
}
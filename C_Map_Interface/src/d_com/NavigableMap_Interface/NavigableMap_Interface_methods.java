package d_com.NavigableMap_Interface;

import java.util.TreeMap;

public class NavigableMap_Interface_methods {

	public static void main(String[] args) 
	{
		TreeMap<Integer, String> map = new TreeMap<>();

        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");
        map.put(50, "E");

        // Returns the entry with the smallest key greater than or equal to the given key
        System.out.println(map.ceilingEntry(25));  // 30=C

        // Returns the smallest key greater than or equal to the given key
        System.out.println(map.ceilingKey(25));    // 30

        // Returns the entry with the largest key less than or equal to the given key
        System.out.println(map.floorEntry(25));    // 20=B

        // Returns the largest key less than or equal to the given key
        System.out.println(map.floorKey(25));      // 20

        // Returns the entry with the smallest key strictly greater than the given key
        System.out.println(map.higherEntry(30));   // 40=D

        // Returns the smallest key strictly greater than the given key
        System.out.println(map.higherKey(30));     // 40

        // Returns the entry with the largest key strictly less than the given key
        System.out.println(map.lowerEntry(30));    // 20=B

        // Returns the largest key strictly less than the given key
        System.out.println(map.lowerKey(30));      // 20
	}
}

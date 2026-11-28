package h_com.IdentityHashMap_class;

import java.util.HashMap;
import java.util.IdentityHashMap;

public class ProgramThatDescribe_IdentityHashMapWorksOnReference {

	public static void main(String[] args) 
	{
		IO.println("Hash Map .... ");
		HashMap<String,Integer> hashMap = new HashMap<>();   //Compare based on Content
		hashMap.put("Java", 1);
		hashMap.put(new String("Java"), 2); 
		IO.println("Size of the HashMap is :"+hashMap.size()); //1
		IO.println(hashMap);

		IO.println("\nIdentity Hash Map .... ");
		IdentityHashMap<String,Integer> ihm = new IdentityHashMap<>();   //Compare based on Reference
		ihm.put("Java", 1);
		ihm.put(new String("Java"), 2);
		IO.println("Size of the IdentityHashMap is :"+ihm.size());//2
		IO.println(ihm);
	}
}

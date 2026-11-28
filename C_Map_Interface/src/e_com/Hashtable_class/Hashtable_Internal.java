package e_com.Hashtable_class;

import java.util.Hashtable;

public class Hashtable_Internal {

	public static void main(String[] args) 
	{
		Hashtable<Integer,String> map = new Hashtable<>();
		map.put(1,"Priyanka");     //stored in 1 bucket
		map.put(2,"Ruby");         //stored in 2 bucket
		map.put(3,"Vibha");        //stored in 3 bucket
		map.put(4,"Kanchan");      //stored in 4 bucket

		map.putIfAbsent(5,"Bina");    //stored in 5 bucket
		map.putIfAbsent(24,"Pooja");  //key % totalBucket = location   -> 24%11 = 2  //stored in 2 bucket
		map.putIfAbsent(26,"Ankita"); //key % totalBucket = location   -> 26%11 = 6  //stored in 4 bucket

		map.putIfAbsent(1,"Sneha");   
		
		IO.println("Updated Map: "+map);
	}
}

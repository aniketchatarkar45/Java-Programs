package a_com.Vector_class;

import java.util.List;

public class Immutable_List {

	public static void main(String[] args) 
	{
		List<Integer> immutableList = List.of(1,2,3,4,5,6,7,8,9,10,11);
//		immutableList.add(10);     //java.lang.UnsupportedOperationException
//		immutableList.remove(0);   //java.lang.UnsupportedOperationException
//		immutableList.set(0, 50);  //java.lang.UnsupportedOperationException
		
		immutableList.forEach(IO::println);
	}
}

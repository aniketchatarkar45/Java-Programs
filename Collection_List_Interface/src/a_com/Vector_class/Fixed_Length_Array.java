package a_com.Vector_class;

import java.util.Arrays;
import java.util.List;

public class Fixed_Length_Array {

	public static void main(String[] args) 
	{
		List<Integer> asList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9); 
//		asList.add(10);    //java.lang.UnsupportedOperationException
//		asList.remove(0);  //java.lang.UnsupportedOperationException
		asList.set(0, 100);  //valid
		asList.forEach(IO::println);
	}
}

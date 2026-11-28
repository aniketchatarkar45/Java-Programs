package c_com.ArrayList_class;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveDuplicates {

	public static void main(String[] args) 
	{
		List<Integer> duplicateList = Arrays.asList(1, 2, 3, 4, 1, 5, 3);
		IO.println("Duplicate List : "+duplicateList);
		
		List<Integer> unuquelst = uniqueList(duplicateList);
		IO.println("Unique List : "+unuquelst);
	}
	
	public static List<Integer> uniqueList(List<Integer> lst)
	{
		List<Integer> uniqueLst = new ArrayList<>();
		
		for(Integer num : lst)
		{
			if(!uniqueLst.contains(num))
			{
				uniqueLst.add(num);
			}
		}
		return uniqueLst;
	}
}

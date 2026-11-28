package f_com.TreeMap_class;

import java.util.TreeMap;

record Student(Integer id, String name) 
{
	
}

public class SortingUsingComparator 
{
	public static void main(String[] args) 
	{
		TreeMap<Student,String> map = new TreeMap<>((s1,s2)-> s1.id().compareTo(s2.id()));  //Valid Comparator
		map.put(new Student(222, "Satish"), "Hyd");
		map.put(new Student(111, "Zuber"), "Bglr");

		map.forEach((k,v) -> System.out.println(k+" "+v));
	}
}

package a_com.HashMap_class;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

record Student(Integer id, String name)
{
	
}

public class putAll_method 
{

	public static void main(String[] args) 
	{
		HashMap<Integer,String> newmap1=new HashMap<>();
		HashMap<Integer,String> newmap2 = new HashMap<>();

		newmap1.put(1, "OCPJP");
		newmap1.put(2, "is");
		newmap1.put(3, "best");

		newmap2.put(4, "exam");
		newmap2.put(5, "by Oracle");

		IO.println("By using putAll() method :");
		newmap1.putAll(newmap2);

		IO.println(newmap1);

		Set<Integer> keySet = newmap1.keySet();  //keys are non-duplicate that's why Set<> as return type.
		IO.println("All the keys :"+keySet);

		Collection<String> values= newmap1.values();  //values are duplicate Set is not required. Collection is general solution.
		IO.println("All the values in map1 :"+values);

		HashMap<Student,String> studentMap = new HashMap<>();
		studentMap.put(new Student(111, "Scott"), "Hyderabad");
		studentMap.put(new Student(222, "Smith"), "Hyderabad");
		studentMap.put(new Student(333, "Allen"), "Hyderabad");
		studentMap.put(new Student(444, "Black"), "Hyderabad");

		HashMap<Student, String> duplicateMap = new HashMap<>(studentMap);
		duplicateMap.forEach((k,v)-> IO.println(k+": "+v));
	}

}

package e_com.TreeSet_class;

import java.util.TreeSet;

record Employee(Integer id, String name) implements Comparable<Employee>
{
	@Override
	public int compareTo(Employee other)
	{
		return this.name().compareTo(other.name());
	}
}

public class Sort_using_Comparable 
{
	public static void main(String[] args) 
	{
		TreeSet<Employee> ts1 = new TreeSet<>();
		ts1.add(new Employee(333, "Scott"));
		ts1.add(new Employee(111, "Zuber")); //compareTo()
		ts1.add(new Employee(222, "Aryan"));
		
		for(Employee emp : ts1)
		{
			IO.println(emp);
		}
		
	}
}

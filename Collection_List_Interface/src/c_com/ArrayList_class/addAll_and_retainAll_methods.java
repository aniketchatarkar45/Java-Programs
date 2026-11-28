package c_com.ArrayList_class;

import java.util .*;
public class addAll_and_retainAll_methods
{
	public static void main(String args[])
	{
		ArrayList<String> al=new ArrayList<>();
		al.add("Virat");
		al.add("Rahul");
		al.add("Rohit");

		Vector<String> v1 = new Vector<>();
		v1.add("Shami");
		v1.add("Bumrah");
		v1.add("Siraj");
		
		IO.println("Add All");
		al.addAll(v1);
		
		al.forEach(IO::println);
		
		IO.println("Retain All");
		ArrayList<String> list = new ArrayList<>();
		list.add("Rohit");
		list.add("Virat");
		list.add("hardik");
		
		Vector<String> list1 = new Vector<>();
		list1.add("Abhishek");
		list1.add("Head");
		list1.add("hardik");
		
		list.retainAll(list1); //common element
		
		IO.println(list);
	}
}
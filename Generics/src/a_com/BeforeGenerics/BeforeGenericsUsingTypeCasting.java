package a_com.BeforeGenerics;

import java.util.ArrayList;

public class BeforeGenericsUsingTypeCasting {

	public static void main(String[] args) 
	{
		ArrayList list = new ArrayList();  //raw type
		list.add("Hyd");
		list.add("Bglr");
		list.add("Pune");
		list.add("Goa");

		for(int i=0; i<list.size(); i++)
		{
			String obj = (String) list.get(i); //Type casting is reqd
			IO.println(obj.toUpperCase());
		}
	}
}

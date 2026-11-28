package g_com.WildCard;

import java.util.ArrayList;

class Parent
{
	
}

class Child extends Parent
{
	
}

public class WildCard_demo1 {

	public static void main(String[] args) 
	{
//		ArrayList<Parent> Ip = new ArrayList<Child>();  //Not possible, Generics are invariant.

		ArrayList <?> Ip = new ArrayList<Child>();  //ArrayList of any reference type.

		ArrayList<Parent> Ip1 = new ArrayList<Parent>();  //same type only, even Child also not allowed.

		ArrayList<Child> Ip2 = new ArrayList<>();  //here only Child allowed

		IO.println("Success");
	}
}

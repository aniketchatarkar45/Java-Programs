package b_com.UsingGenerics;

import java.util.ArrayList;
import java.util.List;

record Dog(String name)
{
	public static List<Dog> getDogObject()
	{
		List<Dog> listOfDog = new ArrayList<>();
		
		listOfDog.add(new Dog("A"));
		listOfDog.add(new Dog("B"));
		listOfDog.add(new Dog("C"));
		
		return listOfDog;
	}
}

public class TypeSafeMethod {

	public static void main(String[] args) 
	{
		Dog dog = Dog.getDogObject().get(0);  //Type casting is not reqd
		IO.println(dog.name());
	}
}

package g_com.WildCard;

import java.util.ArrayList;
import java.util.List;

class Animal
{
	
}

class Dog extends Animal
{
	
}

class Horse extends Animal
{
	
}

class Rabbit extends Animal
{
	
}

public class Upper_Lower_BoundDemo1 {

	public static void main(String[] args) 
	{
		List<? extends Animal> list = new ArrayList<Rabbit>();
		//list.add(new Animal()); //Invalid [add operation not allowed]
		
		List<? super Dog> list1 = new ArrayList<Dog>();
		list1.add(new Dog());  //Allowed
	}
}

package f_com.PolymorphismDoesNotWorkGenerics;

import java.util.ArrayList;
import java.util.List;

abstract class Animal
{
    public abstract void checkup();
}

class Dog extends Animal
{
    @Override
    public void checkup()
    {
        IO.println("Dog checkup");
    }
}

class Cat extends Animal
{
    @Override
    public void checkup()
    {
        IO.println("Cat checkup");
    }
}

class Bird extends Animal
{
    @Override
    public void checkup()
    {
        IO.println("Bird checkup");
    }
}

public class PolymorphismDoesNotWorkGenerics {
	
	public static void checkAnimals(List<Animal> animals)
    {
        for (Animal animal : animals)
        {
            animal.checkup();
        }
    }
	
	/*

	public static void main(String[] args) 
	{
		List<Dog> dogs = new ArrayList<Dog>();
		dogs.add(new Dog());
		dogs.add(new Dog());

		List<Cat> cats = new ArrayList<Cat>();
		cats.add(new Cat());
		cats.add(new Cat());

		List<Bird> birds = new ArrayList<Bird>();
		birds.add(new Bird());
		birds.add(new Bird());

		PolymorphismDoesNotWorkGenerics t = new PolymorphismDoesNotWorkGenerics();
		t.checkAnimals(dogs);
		t.checkAnimals(cats);
		t.checkAnimals(birds);
	}
	
	*/
}


/*
 * Note :- The above program will generate compilation error.

So from the above program it is clear that polymorphism does not work in the same way for generics as it does with
arrays.
 */
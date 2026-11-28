package e_com.PolymorphismWithArray;

//Note :- From this program it is clear that polymorphism (Upcasting) concept works with array.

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

public class PolymorphismWorkWithArray
{
    public static void checkAnimals(Animal... animals)
    {
        for (Animal animal : animals)
        {
            animal.checkup();
        }
    }

    public static void main(String[] args)
    {
        Dog[] dogs = {new Dog(), new Dog()};
        Cat[] cats = {new Cat(), new Cat(), new Cat()};
        Bird[] birds = {new Bird(), new Bird()};

        checkAnimals(dogs);
        checkAnimals(cats);
        checkAnimals(birds);
    }
}

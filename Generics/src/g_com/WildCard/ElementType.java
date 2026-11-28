package g_com.WildCard;

class Fruit
{
    @Override
    public String toString()
    {
        return "Fruit";
    }
}

class Apple extends Fruit
{
    @Override
    public String toString()
    {
        return "Apple";
    }
}

class Basket<E>    //E is a generic type parameter that conventionally stands for Element.
{
    private E element;

    public Basket(E element) // Fruit element = new Apple(); (upcasting)
    {
        this.element = element;
    }

    public E getElement()
    {
        return this.element;
    }
}

public class ElementType 
{
    public static void main(String[] args)
    {
        // E is replaced with Fruit.
        // Apple is a subclass of Fruit, so this assignment is valid.
        Basket<Fruit> basket = new Basket<>(new Apple());

        // getElement() returns Fruit, so explicit down-casting is required.
        Apple apple = (Apple) basket.getElement();

        IO.println(apple); // Calls Apple's toString() method.
    }
}
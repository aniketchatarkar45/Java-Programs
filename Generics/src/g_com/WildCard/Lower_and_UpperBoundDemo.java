package g_com.WildCard;

import java.util.ArrayList;
import java.util.List;

class Alpha
{

}
class Beta extends Alpha
{

}
class Gamma extends Beta
{

}
class A extends Gamma
{

}

public class Lower_and_UpperBoundDemo
{
    public static void main(String[] args)
    {
        // Upper Bound: Allows the specified class or its subclasses.
        List<? extends Number> list1 = new ArrayList<Short>();

        // Lower Bound: Allows the specified class or its super-classes.
        List<? super String> list2 = new ArrayList<Object>();

        // Lower Bound: Beta is a superclass of Gamma, so it is allowed.
        List<? super Gamma> list3 = new ArrayList<Beta>();

        // Invalid: A is a subclass of Gamma, not a superclass of Gamma.
        // List<? super Gamma> list3 = new ArrayList<A>();

        // Raw type: Allows objects of different types without generic type checking.
        List list4 = new ArrayList();

        System.out.println("yes");
    }
}
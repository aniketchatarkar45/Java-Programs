package a_com.HashSet_class;

import java.util.HashSet;

// WAP to show that when we iterate the elements through HashSet then order is un-predictable.

public class OrderIsUn_Predictable
{
    public static void main(String[] argv)
    {
        HashSet<String> hs = new HashSet<>();

        hs.add("Ravi");
        hs.add("Vijay");
        hs.add("Ravi");
        hs.add("Ajay");
        hs.add("Palavi");
        hs.add("Sweta");
        hs.add(null);
        hs.add(null);

        hs.forEach(str -> System.out.println(str));
    }
}
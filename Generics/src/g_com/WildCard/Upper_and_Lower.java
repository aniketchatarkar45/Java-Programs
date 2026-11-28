package g_com.WildCard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class BoundExample
{
    public static void printNumbers(List<? extends Number> list) // Upper-Bounded Wildcard
    {
        // Accepts List<Number> or a List of any subclass of Number.
        // We can read elements as Number, but cannot add non-null elements.

        // list.add(12); // Invalid: The actual element type is unknown.

        for (Number n : list)
        {
            System.out.println(n);
        }
    }

    public static void addNumbers(List<? super Integer> list) // Lower-Bounded Wildcard
    {
        // Accepts List<Integer> or a List of any superclass of Integer.
        // We can safely add Integer values.

        list.add(100);
        list.add(200);
        list.add(300);
    }
}

public class Upper_and_Lower
{
    public static void main(String[] args)
    {
        // Upper Bound:
        // Integer extends Number, so List<Integer> is accepted by printNumbers().
        // This variable itself is a List<Integer>, not an upper-bounded wildcard.

        List<Integer> intList = Arrays.asList(10, 20, 30, 40, 50);

        System.out.println("Printing Integers:");
        BoundExample.printNumbers(intList);

        /*
           //Invalid: Character does not extend Number.
          
           List<Character> charList = Arrays.asList('A', 'B', 'C');
           BoundExample.printNumbers(charList);
         */

        // Lower Bound:
        // Number is a superclass of Integer, so List<Number> is accepted.
        List<Number> numList = new ArrayList<>();

        BoundExample.addNumbers(numList);
        System.out.println("Numbers after adding: " + numList);

        // Integer is the exact bounded type, so List<Integer> is accepted.
        List<Integer> integerList = new ArrayList<>();

        BoundExample.addNumbers(integerList);
        System.out.println("Integer list after adding: " + integerList);

        // Object is a superclass of Integer, so List<Object> is accepted.
        List<Object> objectList = new ArrayList<>();

        BoundExample.addNumbers(objectList);
        System.out.println("Object list after adding: " + objectList);
    }
}
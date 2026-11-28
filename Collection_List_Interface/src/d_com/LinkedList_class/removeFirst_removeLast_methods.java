package d_com.LinkedList_class;

import java.util.LinkedList;
import java.util.ListIterator;

public class removeFirst_removeLast_methods
{
    public static void main(String[] args)
    {
        LinkedList<String> train = new LinkedList<>();

        train.add("Coach A");
        train.add("Coach B");
        train.add("Coach C");

        IO.println("Initial Train: " + train);

        train.addFirst("Engine");
        IO.println("After adding Engine at front: " + train);

        train.addLast("Guard Coach");
        IO.println("After adding Guard Coach at end: " + train);

        train.add(2, "Pantry Coach");
        IO.println("After adding Pantry Coach in middle: " + train);

        IO.println("Reached To destination");

        train.removeFirst();
        System.out.println("After removing first coach: " + train);

        train.removeLast();
        System.out.println("After removing last coach: " + train);

        train.remove(1);
        System.out.println("After removing Pantry Coach from middle: " + train);
    }
}

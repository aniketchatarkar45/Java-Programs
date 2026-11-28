package c_com.ArrayList_class;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

// synchronizedList() + Reading in forward & Backward

public class synchronizedList_method
{
    public static void main(String[] args)
    {
        ArrayList<String> cities = new ArrayList<>();

        cities.add("Hyderabad");
        cities.add("Delhi");
        cities.add("Banglore");
        cities.add("Chennai");

        IO.println("Sorting based on ascending order :");

        cities.sort((s1, s2) -> s1.compareTo(s2));

        IO.println("After Sorting : " + cities);

        List<String> synchronizedList = Collections.synchronizedList(cities);

        IO.println("Synchronized List : " + synchronizedList);

        IO.println("\nRetrieving the element in forward and backward");

        ListIterator<String> listIterator = synchronizedList.listIterator();

        IO.println("\nIn forward direction ..");

        synchronized(synchronizedList)
        {
            while(listIterator.hasNext())
            {
                IO.println(listIterator.next());
            }
        }

        IO.println("\nIn backward direction ..");

        synchronized(synchronizedList)
        {
            while(listIterator.hasPrevious())
            {
                IO.println(listIterator.previous());
            }
        }
    }
}
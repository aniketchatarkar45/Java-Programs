package d_com.LinkedList_class;

import java.util.*;

// Note : Program will not throw any ConcurrentModificationException because elements are modified through own method of ListIterator

public class ListIterator_methods
{
    public static void main(String[] args)
    {
        LinkedList<String> city = new LinkedList<>();

        city.add("Kolkata");
        city.add("Bangalore");
        city.add("Hyderabad");
        city.add("Pune");

        System.out.println(city);

        ListIterator<String> lt = city.listIterator();

        while (lt.hasNext())
        {
            String cityName = lt.next();    

            if (cityName.equals("Kolkata"))
            {
                lt.remove();
            }
            else if (cityName.equals("Hyderabad"))
            {
            	lt.add("Ameerpet");
            }
            else if (cityName.equals("Pune"))
            {
                lt.set("Mumbai");
            }
        }

        city.forEach(System.out::println); //[Banglore, Hyderabad, Ameerpet, Mumbai]
    }
}
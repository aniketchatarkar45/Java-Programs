package b_com.collection_retrieval;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Vector;
import java.util.function.Consumer;

public class PossibleWaysToRetrieveCollectionObject 
{
    public static void main(String[] args) 
    {
        Vector<String> listOfCity = new Vector<>();

        listOfCity.add("Hyderabad");
        listOfCity.add("Kolkata");
        listOfCity.add("Pune");
        listOfCity.add("Indore");
        listOfCity.add("Mumbai");

        // ─── 1. toString() ───────────────────────────
        System.out.println("1) toString()");
        
        System.out.println(listOfCity.toString());

        // ─── 2. for loop ────────────────────────────
        System.out.println("2) ordinary for loop");
        
        for (int i = 0; i < listOfCity.size(); i++) 
        {
            System.out.println(listOfCity.get(i));
        }

        // ─── 3. for-each loop ────────────────────────
        System.out.println("3) for each loop");
        
        for (String city : listOfCity)
        {
            System.out.println(city);
        }

        // ─── 4. Enumeration ──────────────────────────
        System.out.println("4) Enumeration");
        
        Enumeration<String> ele = listOfCity.elements();
        while (ele.hasMoreElements()) 
        {
            System.out.println(ele.nextElement());
        }

        // ─── 5. Iterator ─────────────────────────────
        System.out.println("5) Iterator");
        
        Iterator<String> itr = listOfCity.iterator();
        // Old way:
        while (itr.hasNext()) 
        {
            System.out.println(itr.next());
        }

        // New way (Java 8):
        itr.forEachRemaining(city -> System.out.println(city));
        // both are doing SAME thing internally 

        // ─── 6. ListIterator ─────────────────────────
        System.out.println("6) ListIterator FORWARD");
        
        ListIterator<String> listItr = listOfCity.listIterator();
        while (listItr.hasNext()) 
        {
            System.out.println(listItr.next());
        }
        
        System.out.println("6) ListIterator BACKWARD");
        while (listItr.hasPrevious()) 
        {
            System.out.println(listItr.previous());
        }

        // ─── 7. Spliterator ──────────────────────────
        System.out.println("7) Spliterator");
        
        Spliterator<String> spliterator = listOfCity.spliterator();
        spliterator.forEachRemaining(city -> System.out.println(city));

        // ─── 8. forEach() ────────────────────────────
        System.out.println("8) forEach Method with Lambda");
        	
        Consumer<String> cons1 = city -> IO.println(city);
        listOfCity.forEach(cons1);
        
//        listOfCity.forEach(city -> System.out.println(city));  //directly passing lambda

        // ─── 9. Method Reference ─────────────────────
        System.out.println("9) Method Reference");
        
        listOfCity.forEach(System.out::println);
    }
}
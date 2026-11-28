package d_com.LinkedList_class;

import java.util.Arrays;

//Methods of LinkedList class
import java.util.LinkedList;
import java.util.List;

public class addFirst_addLast_methods
{
 public static void main(String[] argv)
 {
     // Stores the elements based on the index in a non-contiguous memory location
     LinkedList<Integer> numbers = new LinkedList<>();

     numbers.add(100);
     numbers.add(900);
     numbers.add(1200);

     IO.println(numbers.get(1));


     // Adding OR deleting the element from first & last position
     LinkedList<String> listOfNames = new LinkedList<>();

     listOfNames.add("Scott");
     listOfNames.addFirst("Alen");
     listOfNames.addLast("John");

     IO.println(listOfNames); // [Alen, Scott, John]


     listOfNames.removeFirst();
     listOfNames.removeLast();

     IO.println(listOfNames); // [Scott]


     List<String> listOfName = Arrays.asList("Ravi", "Rahul", "Ankit", "Rahul");

     LinkedList<String> name = new LinkedList<>(listOfName);

     name.sort((s1, s2) -> s2.compareTo(s1));

     IO.println(name);
 }
}

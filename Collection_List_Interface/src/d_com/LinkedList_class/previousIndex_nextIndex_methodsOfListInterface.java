package d_com.LinkedList_class;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class previousIndex_nextIndex_methodsOfListInterface
{
    public static void main(String[] args)
    {
        List<String> list = new LinkedList<>();

        list.add("Alpha"); // 0
        list.add("Beta");  // 1
        list.add("Gamma"); // 2

        ListIterator<String> listItr = list.listIterator();

        IO.println("Previous index position : " + listItr.previousIndex()); // -1
        IO.println("Next index position : " + listItr.nextIndex());         // 0

        while (listItr.hasNext())
        {
            IO.println("Inside the while loop cursor position : "
                    + listItr.nextIndex());

            IO.println(listItr.next());

            /*
             * next() method is responsible for moving the cursor
             * to the next index position.
             */
        }
    }
}
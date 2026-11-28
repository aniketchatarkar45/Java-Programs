package e_com.List_Interface_methods;

import java.util.*;

public class List_Interface_methods
{
    public static void main(String[] args)
    {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 20, 40));

        System.out.println("Original List : " + list);

        // 1. Checks whether the List is empty or not.
        System.out.println("isEmpty() : " + list.isEmpty());

        // 2. Removes all elements from the List.
        // list.clear();
        // System.out.println("clear() : " + list);

        // 3. Returns the total number of elements in the List.
        System.out.println("size() : " + list.size());

        // 4. Inserts an element at the specified index.
        list.add(2, 25);
        System.out.println("add(index, element) : " + list);

        // 5. Inserts all elements of a Collection at the specified index.
        list.addAll(3, Arrays.asList(50, 60));
        System.out.println("addAll(index, Collection) : " + list);

        // 6. Retrieves the element at the specified index.
        System.out.println("get(1) : " + list.get(1));

        // 7. Replaces the element at the specified index and returns the old element.
        System.out.println("set(0, 100) : " + list.set(0, 100));
        System.out.println("After set() : " + list);

        // 8. Removes the element at the specified index and returns the removed element.
        System.out.println("remove(1) : " + list.remove(1));
        System.out.println("After remove(index) : " + list);

        // 9. Removes the first matching element and returns true if removed.
        System.out.println("remove(Integer.valueOf(20)) : "
                + list.remove(Integer.valueOf(20)));
        System.out.println("After remove(Object) : " + list);

        // 10. Returns the index of the first occurrence of an element.
        System.out.println("indexOf(20) : " + list.indexOf(20));

        // 11. Returns the index of the last occurrence of an element.
        System.out.println("lastIndexOf(20) : " + list.lastIndexOf(20));

        // 12. Iterates through the List in the forward direction.
        Iterator<Integer> itr = list.iterator();
        System.out.print("iterator() : ");
        while (itr.hasNext())
        {
            System.out.print(itr.next() + " ");
        }
        System.out.println();

        // 13. Iterates through the List in forward and backward directions.
        ListIterator<Integer> litr = list.listIterator();

        System.out.print("listIterator() forward : ");
        while (litr.hasNext())
        {
            System.out.print(litr.next() + " ");
        }

        System.out.print("\nlistIterator() backward : ");
        while (litr.hasPrevious())
        {
            System.out.print(litr.previous() + " ");
        }
        System.out.println();

        // Demonstrates clearing all elements from the List.
        list.clear();
        System.out.println("clear() : " + list);
        System.out.println("isEmpty() after clear() : " + list.isEmpty());
    }
}
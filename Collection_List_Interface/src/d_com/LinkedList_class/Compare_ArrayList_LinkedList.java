package d_com.LinkedList_class;

import java.util.ArrayList;
import java.util.LinkedList;

// Note : For insertion of elements in the beginning, LinkedList is more better than ArrayList

public class Compare_ArrayList_LinkedList
{
    public static void main(String[] args)
    {
        final int ITERATION = 100000;

        ArrayList<Integer> al = new ArrayList<>();

        long startTime = System.currentTimeMillis(); // Start time

        for(int i = 0; i < ITERATION; i++)
        {
            al.add(0, i);
        }

        long endTime = System.currentTimeMillis(); // End time

        System.out.println("Total Time Taken by ArrayList class : "
                + (endTime - startTime) + " ms");


        LinkedList<Integer> list = new LinkedList<>();

        startTime = System.currentTimeMillis(); // Start time

        for(int i = 0; i < ITERATION; i++)
        {
            list.add(0, i);
        }

        endTime = System.currentTimeMillis(); // End time

        System.out.println("Total Time Taken by LinkedList class : "
                + (endTime - startTime) + " ms");
    }
}
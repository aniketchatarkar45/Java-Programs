package c_com.ArrayList_class;

import java.util.ArrayList;
import java.util.Vector;

// Performance Comparison between ArrayList & Vector

public class Comparison_ArrayList_and_Vector
{
    public static void main(String[] args)
    {
        final int ITERATION = 100000;

        Vector<Integer> vector = new Vector<>();

        long startTime = System.currentTimeMillis();

        for(int i = 0; i <= ITERATION; i++)
        {
            vector.add(i);
        }

        long endTime = System.currentTimeMillis();

        IO.println(
            "Total time taken by Vector class : "
            + (endTime - startTime) + " ms"
        );

        ArrayList<Integer> list = new ArrayList<>();

        startTime = System.currentTimeMillis();

        for(int i = 0; i <= ITERATION; i++)
        {
            list.add(i);
        }

        endTime = System.currentTimeMillis();

        IO.println(
            "Total time taken by ArrayList class : "
            + (endTime - startTime) + " ms"
        );
    }
}
package com.aniket.exception_basics;

public class MultipleCatch
{
    public static void main(String[] args)
    {
        try
        {
            int z = 10 / 0;
            IO.println("Z value is :" + z);

            int[] arr = {100, 200, 300, 400};
            IO.println(arr[4]);
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.err.println("Array is out of the bounds");
        }
        catch (ArithmeticException e)
        {
            System.err.println("Divide by zero problem");
        }
        catch (Exception e)
        {
            System.err.println("Some other problem");
        }

        IO.println("Main method completed !!!");
    }
}

package g_com.WildCard;

public class GenericMethod_method_type
{
    public static void main(String[] args)
    {
        Integer[] intArr = {10, 20, 30, 40, 50};
        printArray(intArr);

        System.out.println();

        String[] cities = {"Hyderabad", "Bangalore", "Mumbai", "Kolkata"};
        printArray(cities);
    }

    // <T> declares a generic type parameter T for this method.
    // The method works with arrays of different reference types.
    public static <T> void printArray(T[] array)  //printArray(Integer[] array), printArray(String[] array)
    {
        for (T element : array)   //<T> is mandatory.
        {
            System.out.println(element);
        }
    }
}
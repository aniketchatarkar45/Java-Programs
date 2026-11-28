package c_com.ArrayList_class;

import java.util.ArrayList;

public class CreateDuplicateList
{
    public static void main(String[] args) throws Exception
    {
        ArrayList<String> original = new ArrayList<>();

        original.add("BCA");
        original.add("MCA");
        original.add("BBA");
        original.add("B Tech");

        // 1) Create another object by using Loose Coupling
        ArrayList<String> looseCoupling = new ArrayList<>(original);

        IO.println("Using Loose Coupling : " + looseCoupling);

        // 2) By using clone() method
        @SuppressWarnings("unchecked")
        ArrayList<String> cloned =
                (ArrayList<String>) original.clone();

        IO.println("By using clone method : " + cloned);
    }
}
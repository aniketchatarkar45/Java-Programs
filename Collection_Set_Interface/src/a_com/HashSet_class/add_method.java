package a_com.HashSet_class;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

//add() method return type is boolean.

public class add_method
{
    public static void main(String[] args)
    {
        Boolean[] bool = new Boolean[5];

        Set<Object> set = new HashSet<>();
     
        bool[0] = set.add(12);                //true
        bool[1] = set.add(12);                //false   
        bool[2] = set.add(null);              //true
        bool[3] = set.add("Java");            //true
        bool[4] = set.add(new String("Java")); //false

        IO.println(Arrays.toString(bool));

        set.forEach(IO::println);  //null, 12, Java
    }
}
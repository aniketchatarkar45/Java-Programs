package a_com.HashSet_class;

import java.util.HashSet;
import java.util.Set;

public class InsertIntoHashSet
{
    public static void main(String args[])
    {
        Set<Integer> hs = new HashSet<>();

        hs.add(67);
        hs.add(89);
        hs.add(33);
        hs.add(45);
        hs.add(12);
        hs.add(35);
//        hs.add(35);   //Duplicates are not allowed, it will not generate any error, It will add only original.  
        hs.add(null); 
//        hs.add(null);   //Only One null allowed

        hs.forEach(num -> System.out.println(num));   //Order is not Predictable
    } 
}
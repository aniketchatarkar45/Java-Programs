package a_com.HashMap_class;

import java.util.HashMap;

public class CountTheFrequency 
{
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        String text = "java is fun, java is powerful java is great";

        String[] words = text.split(" ");

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        IO.println("Frequency is: " + map);
    }
}
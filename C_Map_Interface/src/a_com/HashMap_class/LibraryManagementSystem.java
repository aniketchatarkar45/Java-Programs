package a_com.HashMap_class;

import java.util.HashMap;
import java.util.Map;

public class LibraryManagementSystem 
{
    public static void main(String[] args) 
    {
        // Create a HashMap to store book titles and availability
        // true = available, false = borrowed
        HashMap<String, Boolean> library = new HashMap<>();

        library.put("Core Java", true);
        library.put("Advanced Java", true);
        library.put("HTML", false);
        library.put("JavaScript", true);

        IO.println("Initial Library Status:");
        for (HashMap.Entry<String, Boolean> entry : library.entrySet()) {
            IO.println(entry.getKey() + ": " + entry.getValue());
        }

        // Borrow a book
        String bookToBorrow = "Advanced Java";

        if (library.containsKey(bookToBorrow) && library.get(bookToBorrow)) 
        {
            library.put(bookToBorrow, false);
            IO.println(bookToBorrow + " has been borrowed successfully...");
        } 
        else {
            IO.println(bookToBorrow + " book is not available for borrow");
        }

        // Return a book
        String bookToReturn = "HTML";

        if (library.containsKey(bookToReturn) && !library.get(bookToReturn)) 
        {
            library.put(bookToReturn, true);
            IO.println(bookToReturn + " has been returned by the borrower");
        } 
        else {
            IO.println(bookToReturn + " is not borrowed or is not in the library");
        }

        library.forEach((k, v) -> IO.println(k + " : " + v));

        // Check the availability of a book
        String bookToCheck = "JavaScript";

        if (library.containsKey(bookToCheck))
        {
            String availability = library.get(bookToCheck) ? "available" : "borrowed";

            IO.println(bookToCheck + " book is " + availability + ".");
        } 
        else {
            IO.println(bookToCheck + " is not in the library.");
        }

        // Display the final library status
        IO.println("Final Library Status:");

        for (Map.Entry<String, Boolean> entry : library.entrySet()) 
        {
            String status = entry.getValue() ? "Available" : "Borrowed";

            IO.println("Book: " + entry.getKey() + ", Status: " + status);
        }
    }
}
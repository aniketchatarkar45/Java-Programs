package a_com.HashSet_class;

import java.util.HashSet;

//ADD, DELETE, DISPLAY, EXIT

public class CRUD_operations
{
    public static void main(String[] args)
    {
        HashSet<String> hashSet = new HashSet<>();

        while (true)
        {
            System.out.println("Options:");
            System.out.println("1. Add element");
            System.out.println("2. Delete element");
            System.out.println("3. Display HashSet");
            System.out.println("4. Exit");

            System.out.print("Enter your choice (1/2/3/4): ");
            int choice = Integer.parseInt(IO.readln());

            switch (choice)
            {
                case 1 ->
                {
                    String element = IO.readln("Enter the element to add: ");

                    if (hashSet.add(element))
                    {
                        IO.println(element + " added successfully");
                    }
                    else
                    {
                        IO.println("Duplicate element is not allowed");
                    }
                }

                case 2 ->
                {
                    String element = IO.readln("Enter the element to delete: ");

                    boolean isRemoved = hashSet.remove(element);

                    if (isRemoved)
                    {
                        IO.println(element + " deleted successfully");
                    }
                    else
                    {
                        IO.println(element + " is not available to delete");
                    }
                }

                case 3 ->
                {
//                	Consumer<String> cons = (ele) -> {
//                		IO.println(ele);
//                	};
                    hashSet.forEach(ele -> IO.println(ele));
                }

                case 4 ->
                {
                    IO.println("Exiting from application");
                    System.exit(0);
                }
            }
        }
    }
}
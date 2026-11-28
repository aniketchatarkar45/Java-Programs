package d_com.LinkedList_class;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Crud_operations
{
    public static void main(String[] args)
    {
        List<Integer> linkedList = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);

        while (true)
        {
            System.out.println("Linked List: " + linkedList); // []

            System.out.println("1. Insert Element");
            System.out.println("2. Delete Element");
            System.out.println("3. Display Element");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice)
            {
                case 1 ->
                {
                    IO.print("Enter the element to add : ");
                    Integer elementToAdd = Integer.parseInt(scanner.nextLine());

                    linkedList.add(elementToAdd);

                    IO.println(elementToAdd + " is added successfully");
                }

                case 2 ->
                {
                    IO.print("Enter the element to delete : ");

                    if (linkedList.isEmpty())
                    {
                        IO.println("LinkedList is empty, Nothing to delete");
                        break;
                    }

                    int elementToDelete = Integer.parseInt(scanner.nextLine());

                    boolean isRemoved =
                            linkedList.remove(Integer.valueOf(elementToDelete));

                    if (isRemoved)
                    {
                        IO.println(elementToDelete + " is deleted successfully");
                    }
                    else
                    {
                        IO.println(elementToDelete + " is not deleted successfully");
                    }
                }

                case 3 ->
                {
                    linkedList.forEach(IO::println);
                }

                case 4 ->
                {
                    System.out.println("Exiting the program.");
                    scanner.close();
                    System.exit(0);
                }

                default ->
                {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }
}
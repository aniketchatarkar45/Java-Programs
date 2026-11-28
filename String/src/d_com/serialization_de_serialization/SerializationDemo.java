package d_com.serialization_de_serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Scanner;

// Employee class implements Serializable
// Serializable allows objects to be converted into byte streams
class Employee implements Serializable {

    // Maintains version compatibility during serialization/deserialization
    private static final long serialVersionUID = 1L;

    // Instance variables
    private int id;
    private String name;
    private double salary;
    private String address;

    // Private constructor to restrict direct object creation
    private Employee(int id, String name, double salary, String address) {
        super();
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.address = address;
    }

    // Static Factory Method to create Employee objects
    public static Employee getEmployeeObject(
            int id, String name, double salary, String address) {

        return new Employee(id, name, salary, address);
    }

    // Returns Employee object data in readable format
    @Override
    public String toString() {
        return "Employee [id=" + id
                + ", name=" + name
                + ", salary=" + salary
                + ", address=" + address + "]";
    }
}


// Main class for Serialization
public class SerializationDemo {

    public static void main(String[] args) {

        // File path where Employee objects will be stored
        String filePath = "D:\\files\\Employee.txt";

        // try-with-resources automatically closes all resources
        try (Scanner sc = new Scanner(System.in);
             FileOutputStream fout = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fout)) {

            // Read number of Employee objects
            System.out.print("Enter the no of objects: ");
            int noOfObjects = Integer.parseInt(sc.nextLine());

            // Loop to create and serialize multiple Employee objects
            for (int i = 1; i <= noOfObjects; i++) {

                System.out.println("\nEnter Employee Details:");

                System.out.print("Enter Employee Id: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Employee Salary: ");
                double salary = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Employee Address: ");
                String address = sc.nextLine();

                // Create Employee object using Static Factory Method
                Employee emp = Employee.getEmployeeObject(
                        id, name, salary, address);

                // Serialize Employee object into the file
                oos.writeObject(emp);
            }

            System.out.println("\nEmployee Objects Stored Successfully!");

        } catch (IOException e) {

            // Handles file-related and serialization exceptions
            e.printStackTrace();

        } catch (NumberFormatException e) {

            // Handles invalid numeric input
            System.out.println("Please enter valid numeric values.");
            e.printStackTrace();
        }
    }
}


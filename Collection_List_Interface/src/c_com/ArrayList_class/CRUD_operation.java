package c_com.ArrayList_class;


import java.util.ArrayList;
import java.util.List;

// CRUD OPERATION

record Employee(Integer id, String name, Double salary)
{
}

class Organization
{
    private String name;
    private List<Employee> listOfEmployees;

    public Organization(String name)
    {
        super();
        this.name = name;
        listOfEmployees = new ArrayList<>(); // Composition
    }

    public void addEmployee(Employee emp)
    {
        listOfEmployees.add(emp);
        IO.println("Employee Object added successfully");
    }

    public void displayListOfEmployee()
    {
        listOfEmployees.forEach(IO::println);
    }

    public void updateEmployee(Integer id, Double bonus)
    {
        boolean isFound = false;

        for(int i = 0; i < listOfEmployees.size(); i++)
        {
            if(listOfEmployees.get(i).id().equals(id))
            {
                listOfEmployees.set(i,
                    new Employee(
                        id,
                        listOfEmployees.get(i).name(),
                        listOfEmployees.get(i).salary() + bonus
                    )
                );

                IO.println("Employee with id " + id + " is updated ...");

                isFound = true;
                break;
            }
        }

        if(!isFound)
        {
            System.err.println("Employee with id " + id + " is not available");
        }
    }

    public void deleteEmployee(Integer id)
    {
        boolean isDeleted = listOfEmployees.removeIf(emp -> emp.id().equals(id));

        if(isDeleted)
        {
            IO.println("Employee with " + id + " id is deleted !!!");
        }
        else
        {
            System.err.println("Employee with " + id + " id is not available");
        }
    }
}

public class CRUD_operation
{
    public static void main(String[] args)
    {
        Organization wipro = new Organization("Wipro Limited");

        while(true)
        {
            IO.println("\nMenu for Operation :");
            IO.println("1) Insert Employee Objects");
            IO.println("2) Display Employee Objects");
            IO.println("3) Update Employee Object");
            IO.println("4) Delete Employee Object");
            IO.println("5) Exit\n");

            Integer choice = Integer.valueOf(
                IO.readln("Enter your Choice : ")
            );

            switch(choice)
            {
                case 1 ->
                {
                    Integer id = Integer.valueOf(
                        IO.readln("Enter Employee id : ")
                    );

                    String name = IO.readln("Enter Employee Name : ");

                    Double salary = Double.valueOf(
                        IO.readln("Enter Employee Salary : ")
                    );

                    wipro.addEmployee(
                        new Employee(id, name, salary)
                    );
                }

                case 2 ->
                {
                    wipro.displayListOfEmployee();
                }

                case 3 ->
                {
                    Integer id = Integer.valueOf(
                        IO.readln("Enter Employee id to update : ")
                    );

                    Double bonus = Double.valueOf(
                        IO.readln("Enter bonus amount : ")
                    );

                    wipro.updateEmployee(id, bonus);
                }

                case 4 ->
                {
                    Integer id = Integer.valueOf(
                        IO.readln("Enter Employee id to delete : ")
                    );

                    wipro.deleteEmployee(id);
                }

                case 5 ->
                {
                    IO.println("Exiting from Application");
                    System.exit(0);
                }

                default ->
                {
                    IO.println("Invalid Choice");
                }
            }
        }
    }
}

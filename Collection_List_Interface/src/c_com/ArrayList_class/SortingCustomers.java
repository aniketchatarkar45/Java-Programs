package c_com.ArrayList_class;

import java.util.*;

record Customer(Integer customerNumber, String customerName, Double customerBill)
{

}

public class SortingCustomers {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        IO.println("Enter no of Customers : ");
        int n = sc.nextInt();
        sc.nextLine();

        ArrayList<Customer> customers = new ArrayList<Customer>();

        for(int i=0; i<n; i++)
        {
        	IO.println("Enter customer number : ");
            Integer number = sc.nextInt();
            sc.nextLine();
            
            IO.println("Enter customer name : ");
            String name = sc.nextLine();
            
            IO.println("Enter customer bill : ");
            Double bill = sc.nextDouble();

            customers.add(new Customer(number, name, bill));
        }
        
        IO.println("***** Choose your option *****");
        IO.println("1. Sort customers using NUMBER.");
        IO.println("2. Sort customers using NAME.");
        IO.println("3. Sort customers using BILL.");
        
        int choice = sc.nextInt();
        sc.nextLine();
    
            switch(choice)
            {
                case 1 ->
                {
                    Collections.sort(customers, (c1, c2) -> c1.customerNumber().compareTo(c2.customerNumber()));
                }
                case 2 ->
                {
                    Collections.sort(customers, (c1, c2) -> c1.customerName().compareTo(c2.customerName()));   
                }
                case 3 ->
                {
                    Collections.sort(customers, (c1, c2) -> c2.customerBill().compareTo(c1.customerBill()));
                }
                default ->
                {
                    IO.println("Invalid Choice!!");
                    System.exit(0);
                }
            }
        
       String msg = choice == 1 ? "Number" : choice == 2 ? "Name" : "Bill";

       IO.println("Sorted Customer Details (" + msg + "): ");
        
        for(Customer customer : customers)
        {
            IO.println(customer.customerNumber()+" "+customer.customerName()+" "+customer.customerBill());
        }
    }
}

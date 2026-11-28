package c_com.ArrayList_class;

import java.util.ArrayList;
import java.util.List;

/*
 * OLA Ride Application for Customer to print bill based on different Criteria
 *
 * a) For every new Customer first ride is free
 * b) Up to 4 KM bill is 80 RS
 * c) After 4 KM, for every KM, Customer Need to pay 9 RS Per KM
 */

record Customer1(Integer id, String name, String pickuplocation, String dropLocation, Integer distance, Long phone)
{
}

class CabService
{
    private String name;
    private List<Customer1> listOfCustomers;

    public CabService(String name)
    {
        super();
        this.name = name;
        listOfCustomers = new ArrayList<>();
    }

    public String getName()
    {
        return this.name;
    }

    // Helper Method (For Customer Validation)
    private boolean isFirstCustomer(Customer1 customer)
    {
        for(Customer1 cust : listOfCustomers)
        {
            try {
				if(cust.id().equals(customer.id()))
				{
				    return false;
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }

        return true;
    }

    private void addCustomer(Customer1 customer)
    {
        listOfCustomers.add(customer);
        IO.println("Customer Registered successfully");
    }

    public double printBill(Customer1 customer)
    {
        double bill = 0.0;

        if(this.isFirstCustomer(customer))
        {
            this.addCustomer(customer);

            IO.println("You are a new Customer");

            bill = 0.0;
        }
        else if(customer.distance() <= 4)
        {
            bill = 80.0;
        }
        else
        {
            bill = 80 + (customer.distance() - 4) * 9;
        }

        return bill;
    }
}

public class OLA_app
{
    public static void main(String[] args)
    {
        CabService ola = new CabService("OLA");

        Customer1 c1 = new Customer1(111, "Scott", "Ameerpet", "Koti", 12, 9999999999L);

        IO.println("Dear " + c1.name() +" your bill is : " + ola.printBill(c1));

        c1 = new Customer1(111, "Scott", "Ameerpet", "Koti", 12, 9999999999L);

        IO.println("Dear " + c1.name() +" your bill is : " + ola.printBill(c1));

        c1 = new Customer1(111, "Scott", "Ameerpet", "Panjagutta", 3, 9999999999L);

        IO.println("Dear " + c1.name() +" your bill is : " + ola.printBill(c1));

        Customer1 c2 = new Customer1(222, "Smith", "Ameerpet", "Durgam Cheru", 16, 8888888888L);

        IO.println("Dear " + c1.name() +" your bill is : " + ola.printBill(c1));

        c2 = new Customer1(222, "Smith", "Ameerpet", "Durgam Cheru", 16, 8888888888L);

        IO.println("Dear " + c1.name() +" your bill is : " + ola.printBill(c1));

        c2 = new Customer1(222, "Smith", "Ameerpet", "Moosapet", 16, 8888888888L);

        IO.println("Dear " + c1.name() +" your bill is : " + ola.printBill(c1));
    }
}
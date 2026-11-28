package a_com.Vector_class;

import java.util.List;
import java.util.Vector;

////Fetch all the premium customer whose bill is greater then 1 lakh

record Customer(Integer id, String name, Double bill)
{
	
}

public class FetchingDataBasedOnGivenCondition {

	public static void main(String[] args) 
	{
		Customer c1 = new Customer(101, "Scott", 6000D);
		Customer c2 = new Customer(102, "David", 7000D);
		Customer c3 = new Customer(103, "Miller", 11000D);
		Customer c4 = new Customer(104, "Addams", 13000D);
		Customer c5 = new Customer(105, "John", 3000D);
		Customer c6 = new Customer(106, "Smith", 12000D);
		Customer c7 = new Customer(107, "Alen", 9000D);
		Customer c8 = new Customer(108, "Bob", 10000D);
		
		Vector<Customer> listOfCustomers = new Vector<>();
		
		listOfCustomers.add(c1);
		listOfCustomers.add(c2);
		listOfCustomers.add(c3);
		listOfCustomers.add(c4);
		listOfCustomers.add(c5);
		listOfCustomers.add(c6);
		listOfCustomers.add(c7);
		listOfCustomers.add(c8);
		
		IO.println("Original Customer List : ");
		for(Customer customer : listOfCustomers)
		{
			IO.println(customer);
		}
		
		List<Customer> premiumCustomers = new Vector<>();
		
		for(Customer customer : listOfCustomers)
		{
			if(customer.bill() >= 10000)
			{
				premiumCustomers.add(customer);
			}
		}
		
		IO.println("\nPremium Customer List : ");
		for(Customer customer : premiumCustomers)
		{
			IO.println(customer);
		}
	}
}

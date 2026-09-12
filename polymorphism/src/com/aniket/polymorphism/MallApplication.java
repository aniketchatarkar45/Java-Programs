package com.aniket.polymorphism;

public class MallApplication  
{
    public static void main(String[] args) 
    {
        int choice = Integer.parseInt(IO.readln("Please enter Customer type :"));
        
        String name = IO.readln("Please Enter your Name :");

        int noOfItems = Integer.parseInt(IO.readln("Enter number of Items :"));
        
        String[]  itemNames = new String[noOfItems];
        double[] itemPrices = new double[noOfItems];

        for(int i = 0; i < noOfItems; i++)
        {
            itemNames[i] = IO.readln("Enter Item Name : ");
            itemPrices[i] = Double.parseDouble(IO.readln("Enter Item price : "));
        }
        
        
//        Customer cust;

        switch(choice)
        {
            case 1 ->
            {
                Customer cust = new GeneralCustomer(name);
                generateBill(cust, itemPrices);
            }

            case 2 ->
            {
            	Customer cust = new PrimeCustomer(name);
            	generateBill(cust, itemPrices);
            }

            case 3 ->
            {
            	Customer cust = new VIPCustomer(name);
            	generateBill(cust, itemPrices);
            }
        }
    }

	public static void generateBill(Customer customer, double ...prices)
	{
		customer.calculateBill(prices);
		customer.printDetails();
	}
}

class Customer
{
    protected String name;
    protected double totalBill;

    public Customer(String name)
    {
        if(name == null || name.trim().isEmpty())
        {
            System.out.println("Customer name cannot be empty.");
            System.exit(0);
        }

        this.name = name;
    }

    public double calculateBill(double ...prices)
    {
        for(double price : prices)
        {
           this.totalBill += price; 
        }
        return this.totalBill;
    }

    public void printDetails()
    {
        IO.println("Customer: "+name);
        IO.println("Total cost Rs : "+totalBill);
        IO.println("No discount for general customers.");
    }
}

class GeneralCustomer extends Customer
{
    public GeneralCustomer(String name)
    {
        super(name);
    }

    @Override
    public double calculateBill(double ...prices)
    {
        return super.calculateBill(prices);
    }
}

class PrimeCustomer extends Customer
{
    protected double discountRate = 10.0;   

    public PrimeCustomer(String name)
    {
        super(name);
    } 

    @Override
    public double calculateBill(double ...prices)
    {
        return super.calculateBill(prices);
    }

    @Override
    public void printDetails()
    {
        double discount =  (totalBill * discountRate) /100;
        double finalBill = totalBill - discount;

        IO.println("Customer: "+name);
        IO.println("Total cost RS : "+totalBill);
        IO.println("Discount RS : "+discount);
        IO.println("Final amount RS : "+finalBill);
    }
}

class VIPCustomer extends Customer
{
    public VIPCustomer(String name)
    {
        if(name == null || name.trim().isEmpty())
        {
            System.out.println("Customer name cannot be empty.");
            System.exit(0);
        }
        super(name);
    } 

    protected double discountRate = 15.0; 

    @Override
    public double calculateBill(double ...prices)
    {
        return super.calculateBill(prices);
    }

    @Override
    public void printDetails()
    {
        double discount = (totalBill * discountRate) /100;
        double finalBill = totalBill - discount;

        IO.println("Customer: "+name);
        IO.println("Total cost RS : "+totalBill);
        IO.println("Discount RS : "+discount);
        IO.println("Final amount RS : "+finalBill);
    }
}

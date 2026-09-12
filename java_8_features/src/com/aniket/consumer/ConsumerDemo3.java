package com.aniket.consumer;

import java.util.Scanner;
import java.util.function.Consumer;

public class ConsumerDemo3 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		IO.println("Enter a id : ");
        int id = sc.nextInt();
        
        IO.println("Enter a Table Number : ");
        int tableNumber = sc.nextInt();
        
        IO.println("Enter a Amount : ");
        int amount = sc.nextInt();

        Order order1 = new Order(id, tableNumber, amount);        

        Consumer<Order> displayOrder = (or) ->
        {
            if(or.tableNumber > 0)
            {
                IO.println("Order Served: Dine-In");
            }
            else
            {
                IO.println("Order Served: Takeaway");
            }
        };

        displayOrder.accept(order1);
        
        sc.close();
	}
}

class Order
{
    int id; 
    int tableNumber;
    int amount;

    public Order(int id, int tableNumber, int amount)
    {
        this.id = id;
        this.tableNumber = tableNumber;
        this.amount = amount;
    }
}


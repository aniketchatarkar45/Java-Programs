package m_Inter_Thead_Communication;

import java.util.*;

class Restaurant
{
    private String name;
    private String order;
    private boolean isOrderReady = false;

    public Restaurant(String name)
    {
        this.name = name;
    }

    public synchronized void placeOrder(String order)
    {
        this.order = order;

        IO.println("Waiter: Placed order for "+order);

        try
        {
            while(!isOrderReady)
            {
                wait();
            }
        }
        catch(InterruptedException e)
        {
            IO.println(e);
        }

        IO.println("Waiter: Serving the "+order);
    }

    public synchronized void prepareOrder() 
    {
        IO.println("Chef: Preparing "+order);

        try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            IO.println(e);
        }

        isOrderReady = true;

        IO.println("Chef: "+order+" is ready!");

        notify();
    }

    public String getRestaurantName()
    {
        return this.name;
    }
}

class Waiter extends Thread
{
    private Restaurant restaurant;   //HAS-A Relational
    private String orderName;

    public Waiter(Restaurant restaurant)
    {
        this.restaurant = restaurant;
    }

    public void acceptOrder(String orderName) 
    {
        this.orderName = orderName;
    }

    @Override
    public void run()
    {
        restaurant.placeOrder(orderName);
    }
}

class Chef extends Thread
{
    private Restaurant restaurant;   //HAS-A Relational

    public Chef(Restaurant restaurant)
    {
        this.restaurant = restaurant;
    }

    @Override
    public void run()
    {
        restaurant.prepareOrder();
    }
}

public class WaiterChefITCSystem
{
    public static void main(String[] args) 
    {   
        Scanner sc= new Scanner(System.in);
        
        IO.println("Enter the restaurant name: ");
        String restaurantName = sc.nextLine();

        IO.println("Enter the Order name: ");
        String orderName = sc.nextLine();

        Restaurant res = new Restaurant(restaurantName);

        IO.println("Welcome to " +res.getRestaurantName()+ " Restaurant!!!");

        Waiter waiter = new Waiter(res);
        Chef chef = new Chef(res);

        waiter.acceptOrder(orderName);

        waiter.start();
        chef.start();  
        
        sc.close();
    }
}

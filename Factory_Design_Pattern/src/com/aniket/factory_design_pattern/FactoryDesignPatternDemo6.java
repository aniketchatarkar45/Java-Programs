package com.aniket.factory_design_pattern;

import java.util.*;

public class FactoryDesignPatternDemo6 {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        IO.println("Enter a type: ");
        String type = sc.nextLine();
        
        IO.println("Enter total Distance: ");
        double distance = sc.nextDouble();
        
        IO.println("Enter total Weight: ");
        double weight = sc.nextDouble();

        DeliveryService service = DeliveryFactory.getService(type);
        IO.println("Final Delivery Cost: "+service.calculateCost(distance, weight));
        
        sc.close();
    }
}

class DeliveryFactory
{
    public static DeliveryService getService(String type)
    {
        if(type.equalsIgnoreCase("bike")){
            return new BikeDelivery();
        } else if(type.equalsIgnoreCase("truck")){
            return new TruckDelivery();
        } else if(type.equalsIgnoreCase("drone")){
            return new DroneDelivery();
        } else {
            return null;
        }
    }
}

interface DeliveryService
{
    double calculateCost(double distance, double weight);
}

class BikeDelivery implements DeliveryService
{
    @Override
    public double calculateCost(double distance, double weight)
    {
        double baseCost = distance * 5;
    
        if(weight >= 5)
        {
            return baseCost + 50;
        }

        return baseCost;
    }
}

class TruckDelivery implements DeliveryService
{
    @Override
    public double calculateCost(double distance, double weight)
    {
        double baseCost = distance * 10;
      
        if(weight > 20)
        {
            return baseCost + distance * 2;
        }

        return baseCost;
    }
}

class DroneDelivery implements DeliveryService
{
    @Override
    public double calculateCost(double distance, double weight)
    {
        double baseCost = 500;

        if(distance > 10)
        {
            IO.println("Drone delivery not allowed for distance above 10 km");
            System.exit(0);
        }
        
        return baseCost;
    }
}

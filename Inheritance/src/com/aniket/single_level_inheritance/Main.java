package com.aniket.single_level_inheritance;

public class Main
{
    public static void main(String []args)
    {
        Car c = new Car();

        c.brand = IO.readln();
        c.speed = Integer.parseInt(IO.readln());
        c.model = IO.readln();
        c.fuelType = IO.readln();

        c.displayCarDetails();
    }
}

class Vehicle
{
    String brand;
    int speed;

    public void displayVehicleDetails()
    {	
        IO.println("Vehicle Brand: "+brand);
        IO.println("Vehicle Speed: "+speed);
    }
}

class Car extends Vehicle
{
    String model;
    String fuelType;

    public void displayCarDetails() 
    {
        displayVehicleDetails();

        IO.println("Car Model: "+model);
        IO.println("Fuel Type: "+fuelType);
    }
}

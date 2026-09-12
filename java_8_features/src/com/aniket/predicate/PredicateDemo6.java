package com.aniket.predicate;

import java.util.function.Predicate;

record Car(int model, String color, int mileage, String engine)
{
	
}

public class PredicateDemo6 
{
	public static void main(String[] args)
	{
		// Predicate + Lambda
		Predicate<Car> p6 = (car) -> 
		{
			if(car.model() >= 2022 && car.color().equalsIgnoreCase("white") && car.mileage() >= 20 && car.engine().equalsIgnoreCase("petrol"))
			{
				return true;
			}
			else {
				return false;
			}			
		};
		
		Car[] cars = new Car[5];
		
		cars[0] = new Car(2025, "white", 25, "petrol");
		cars[1] = new Car(2019, "red", 22, "electric");
		cars[2] = new Car(2022, "white", 25, "petrol");
		cars[3] = new Car(2023, "white", 25, "petrol");
		cars[4] = new Car(2020, "white", 25, "petrol");
		
		for(Car car : cars)
		{
			boolean isReady = p6.test(car);
			
			if(isReady)
			{
				IO.println("Car is ready for re-sale");
			}
			else
			{
				IO.println("Customer Criateria is not Matching");
			}			
		}
	}
}

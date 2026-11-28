package com.exceptionUsingArray;

import java.util.*;

class SensorException extends Exception
{
    public SensorException(String msg)
    {
        super(msg);
    }
}

@FunctionalInterface
interface HealthRule  
{
    public void validate(int reading) throws SensorException;
}

public class SensorHealthEvaluation
{
    public static void evaluate(int[] readings, HealthRule rule) throws SensorException
    {
        for(int reading : readings)
        {
            System.out.println("Checking sensor reading: " + reading);

            rule.validate(reading);
        }

        System.out.println("All sensors healthy");
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of readings:");
        int numberOfReadings = sc.nextInt();

        int readings[] = new int[numberOfReadings];

        System.out.println("Enter " + numberOfReadings + " sensor readings:");

        try
        {
            for(int i=0; i<readings.length; i++)
            {
                readings[i] = sc.nextInt();
            }

            // Lambda Expression
            HealthRule rule = (reading) -> 
            {
                if(reading < 10)
                {
                    throw new SensorException("Error: Sensor failure");
                }
            };

            System.out.println("Sensor readings received successfully.");

            evaluate(readings, rule);
        }
        catch(SensorException e)
        {
            IO.println(e.getMessage());
        }
    }
}

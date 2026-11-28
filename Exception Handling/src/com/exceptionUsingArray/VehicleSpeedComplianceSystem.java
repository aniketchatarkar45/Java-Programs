package com.exceptionUsingArray;

import java.util.*;

class SpeedCheckService 
{
    public void validate(int[] speeds)
    {

    }
}

class HighwaySpeedCheckService extends SpeedCheckService
{
    @Override
    public void validate(int[] speeds)
    {
        for(int i=0; i<speeds.length; i++)
        {
            if(speeds[i] > 120)
            {
                throw new IllegalStateException("Error: Speed limit exceeded");
            }
        }

        IO.println("All vehicles within speed limit");
    }
}

public class VehicleSpeedComplianceSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        int noOfVehicles = sc.nextInt();

        try(sc)
        {
            int[] vahicles = new int[noOfVehicles];

            for(int i=0; i<vahicles.length; i++)
            {
                vahicles[i] = sc.nextInt();
            }

            SpeedCheckService obj = new HighwaySpeedCheckService();
            obj.validate(vahicles);
        }
        catch(IllegalStateException e)
        {
            IO.println(e.getMessage());
        }
    }
}

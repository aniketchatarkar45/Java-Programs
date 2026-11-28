package com.exceptionUsingArray;

import java.util.*;

@FunctionalInterface
interface AttendanceRule 
{
    public boolean validate(int percent);
}

class AttendanceService
{
    public void verify(int[] attendance, AttendanceRule rule)
    {
        for(int percent : attendance)
        {
            if(!rule.validate(percent))
            {
                throw new IllegalStateException("Error: Attendance below compliance limit");
            }
        }
        IO.println("Attendance compliant");
    }
}

public class StudentAttendanceComplianceSystem
{
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);

        int noOfStudents = sc.nextInt();

        int attendace[] = new int[noOfStudents];

        for(int i=0; i<attendace.length; i++)
        {
            attendace[i] = sc.nextInt();
        }

        //Lambda
        AttendanceRule rule = percent -> percent >= 75;

        AttendanceService service = new AttendanceService();

        try(sc)
        {
            service.verify(attendace, rule);
        }
        catch(IllegalStateException e)
        {
            IO.println(e.getMessage());
        }
    }
}

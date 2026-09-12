package com.aniket.function;

import java.util.function.*;

public class FunctionDemo4 
{
    public static void main(String[] args) 
    {
        Function<Double, String> taxCalc = (sal) ->
        {
            if(sal>=1000000)
            {
                return "High Tax";
            }
            else if(sal>=500000)
            {
                return "Medium Tax";
            }
            else {
                return "Low Tax";
            }
        };

        double annualSalary = Double.parseDouble(IO.readln("Enter Annual Salary: "));

        IO.println(taxCalc.apply(annualSalary));
    }
}

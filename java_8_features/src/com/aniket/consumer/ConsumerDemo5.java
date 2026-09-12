package com.aniket.consumer;

public class ConsumerDemo5 {
    public static void main(String[] args)
    {
        BonusCalculator calc = (sal, rate) ->
        {
            if(rate >= 4)
            {
                return sal * 0.20;
            }
            else if(rate == 3)
            {
                return sal * 0.10;
            }
            else {
                return 0.0;
            }
        };
        IO.println("Bonus Amount = "+calc.calculateBonus(Double.parseDouble(IO.readln("Enter Salary: ")), Integer.parseInt(IO.readln("Enter Rate: "))));
    }
}

@FunctionalInterface
interface BonusCalculator
{
    double calculateBonus(double salary, int rating);
}

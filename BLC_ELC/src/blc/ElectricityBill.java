package blc;

public class ElectricityBill
{
	public static void calculateBill(int units)
	{	
		double bill = 0;
		
		if(units >= 1 && units <= 100)
		{
			bill = units * 5;
		}
		else if(units >= 101 && units <= 300)
		{
			bill = 500 + (units - 100) * 7;
		}
		else
		{
			bill = 500 + 1400 + (units - 300) * 10;
		}
		
		System.out.println("Total Bill : "+bill);
	}
}

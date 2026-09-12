package blc;

public class BillSystem {
	public static double calculateBill(double ...prices)
	{
		double sum = 0.0;
		
		for(double price : prices)
		{
			sum = sum + price;
		}
		
		return sum;
	}
}

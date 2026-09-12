package blc;

public class Hotel {
	public static double calculateTotalAmount(double roomRate, int days)
	{
		double totalBill = roomRate * days;
		return totalBill;
	}
	
	public static double calculateDiscountedAmount(int days, double totalAmount)
	{
		if(days == 1 || days == 2)
		{
			return totalAmount;
		}
		else if(days == 3 || days == 4)
		{
			return totalAmount = totalAmount - (totalAmount * 5 / 100);
		}
		else if(days >= 5 && days <= 9)
		{
			return totalAmount = totalAmount - (totalAmount * 10 / 100);
		}
		else
		{
			return totalAmount = totalAmount - (totalAmount * 20 / 100);
		}
	}
}

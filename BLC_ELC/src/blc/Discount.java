package blc;

public class Discount {
	public static double calculateDiscount(double billAmount)
	{
		double totalBill = 0.0;
		
		if(billAmount >= 5000)
		{
			totalBill = billAmount - (billAmount * 20 / 100);
		}
		else if(billAmount >= 3000)
		{
			totalBill = billAmount - (billAmount * 15 / 100);
		}
		else if(billAmount > 1000)
		{
			totalBill = billAmount - (billAmount * 10 / 100);
		}
		else
		{
			totalBill = billAmount - (billAmount * 5 / 100);
		}
		
		return totalBill;
	}
}

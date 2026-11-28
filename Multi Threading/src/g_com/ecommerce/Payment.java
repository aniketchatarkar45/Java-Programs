package g_com.ecommerce;

public class Payment extends Thread 
{
	double price = ProductSearch.getPrice();
	int qty;
	
	double userEnteredPrice;
	
	public Payment(int qty, double userEnteredPrice)
	{
		this.qty = qty;
		this.userEnteredPrice = userEnteredPrice;
	}
	
	@Override
	public void run() 
	{
		IO.println("Processing payment...");
		
		try
		{
			Thread.sleep(2000);
			
			double total = qty * price;
			
			IO.println("Total Amount: " + total);
			
			if(total != userEnteredPrice)
			{
				throw new InterruptedException("Payment Failed!, youre trying to pay Rs. "+userEnteredPrice);
			}
			else
			{
				IO.println("Payment successful!, Rs. "+userEnteredPrice);
			}
		}
		catch(InterruptedException e)
		{
			System.err.println(e.getMessage());
		}
	}
}

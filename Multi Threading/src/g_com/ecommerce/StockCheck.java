package g_com.ecommerce;

public class StockCheck extends Thread
{
	int stock = 10;
	int qty;
	
	public StockCheck(int qty)
	{
		this.qty = qty;
	}

	@Override
	public void run()
	{	
		IO.println("Checking product stock...");
		
		try
		{
			Thread.sleep(2000);
			
			if(stock < qty)
			{
				throw new InterruptedException("Stock is NOT available!!!");
			}
			else
			{
				IO.println("Product is in stock!");
				stock = stock - qty;
			}
		}
		catch(InterruptedException e)
		{
			System.err.println(e.getMessage());
		}
	}
}

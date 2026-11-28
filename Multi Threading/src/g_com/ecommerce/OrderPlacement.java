package g_com.ecommerce;

public class OrderPlacement extends Thread
{
	@Override
	public void run()
	{
		IO.println("Placing order...");
		
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			IO.println(e.getMessage());
		}
		
		IO.println("Order placed successfully!");
	}	
}

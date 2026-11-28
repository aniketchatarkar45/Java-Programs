package g_com.ecommerce;

public class Delivery extends Thread
{
	@Override
	public void run()
	{
		IO.println("Preparing order for delivery...");
		
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		IO.println("Order dispatched for delivery!");
	}
}

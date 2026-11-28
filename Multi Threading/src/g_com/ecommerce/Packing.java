package g_com.ecommerce;

public class Packing extends Thread
{
	@Override
	public void run()
	{
		IO.println("Packing the order...");
		
		try
		{
			Thread.sleep(2000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		IO.println("Order packed successfully!");
	}
}

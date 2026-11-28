package e_com.join;

public class OlaRidingAppUsingRunnable 
{
	public static void main(String []args) throws InterruptedException
	{
		Runnable riding = () -> 
		{
			System.out.println("User requested a ride...");

	        try
	        {
	            Thread.sleep(2000);
	        }
	        catch (InterruptedException e)
	        {
	            e.printStackTrace();
	        }

	        System.out.println("Searching for nearby drivers...");
		};
		
		Runnable driving = () ->
		{
			try
	        {
	            Thread.sleep(3000);
	        }
	        catch (InterruptedException e)
	        {
	            e.printStackTrace();
	        }

	        System.out.println("Driver found and assigned!");
		};
		
		Runnable faring = () ->
		{
			System.out.println("Calculating estimated fare...");

	        try
	        {
	            Thread.sleep(1500);
	        }
	        catch (InterruptedException e)
	        {
	            e.printStackTrace();
	        }

	        System.out.println("Estimated fare: 135.75 RS.");
		};
		
		Runnable	 tracking = () ->
		{
			for (int i = 20; i <= 100; i += 20)
	        {
	            System.out.println("Ride progress: " + i + "%");

	            try
	            {
	                Thread.sleep(500);
	            }
	            catch (InterruptedException e)
	            {
	                e.printStackTrace();
	            }
	        }

	        System.out.println("Ride completed!");
		};
		
		Runnable payment = () ->
		{
			System.out.println("Processing payment...");

	        try
	        {
	            Thread.sleep(2000);
	        }
	        catch (InterruptedException e)
	        {
	            e.printStackTrace();
	        }

	        System.out.println("Payment successful!");
		};
		
		Runnable rating = () ->
		{
			System.out.println("Requesting user rating...");

	        try
	        {
	            Thread.sleep(1000);
	        }
	        catch (InterruptedException e)
	        {
	            e.printStackTrace();
	        }

	        System.out.println("User rated the ride: 5 star");
		};
		
		Thread ride = new Thread(riding);
		Thread driver = new Thread(driving);
		Thread fare = new Thread(faring);
		Thread track = new Thread(tracking);
		Thread pay = new Thread(payment);
		Thread rate = new Thread(rating);
		
		ride.start();
		fare.start();
		
		ride.join();
		
		driver.start();
		driver.join();
		
		fare.join();
		
		track.start();
		track.join();
		
		pay.start();
		pay.join();
		
		rate.start();
		rate.join();	
	}
}

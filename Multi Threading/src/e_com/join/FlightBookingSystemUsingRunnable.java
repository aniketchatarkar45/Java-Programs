package e_com.join;

public class FlightBookingSystemUsingRunnable 
{
	public static void main(String[] args) throws InterruptedException 
	{
		Runnable flightSearch = () ->
		{
			IO.println("Searching available flights...");
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
			
			IO.println("Flight found!");
		};
		
		Runnable seatAvailability = () ->
		{
			IO.println("Checking seat availability...");
			try
			{
				Thread.sleep(2000);
			} catch(InterruptedException  e)
			{
				e.printStackTrace();
			}
			
			IO.println("Seat available!");
		};
		
		Runnable fareCalculation = () ->
		{
			IO.println("Calculating flight fare...");
			
			try
			{
				Thread.sleep(1500);
			}
			catch(InterruptedException  e)
			{
				e.printStackTrace();
			}
			
			IO.println("Total fare: 12500 RS.");
		};
		
		Runnable passengerDetails = () ->
		{
			IO.println("Verifying passenger details...");
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e)
			{
				e.printStackTrace();
			}
			
			IO.println("Passenger details verified!");
		};
		
		Runnable paymentProcessing = () ->
		{
			IO.println("Processing payment...");
			
			try
			{
				Thread.sleep(2000);
			}
			catch(InterruptedException  e)
			{
				e.printStackTrace();
			}
			
			IO.println("Payment successful!");
		};
		
		Runnable ticketGeneration = () ->
		{
			IO.println("Generating flight ticket...");
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
			
			IO.println("Flight ticket generated successfully!");
		};
		
		Thread fsearch = new Thread(flightSearch);
		Thread savailability = new Thread(seatAvailability);
		Thread fare = new Thread(fareCalculation);
		Thread details = new Thread(passengerDetails);
		Thread payment = new Thread(paymentProcessing);
		Thread tgenaration = new Thread(ticketGeneration);
		
		
		fsearch.start();
		savailability.start();
		
		fare.start();
		fare.join();
		
		savailability.join();
		
		fsearch.join();
		
		details.start();
		details.join();
		
		payment.start();
		payment.join();
		
		tgenaration.start();
		tgenaration.join();
	}
}

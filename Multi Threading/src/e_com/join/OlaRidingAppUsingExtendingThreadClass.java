package e_com.join;

class RideRequest extends Thread
{
    public void run()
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
    }
}

class DriverAssignment extends Thread
{
    public void run()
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
    }
}

class FareCalculation extends Thread
{
    public void run()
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
    }
}

class LiveTracking extends Thread
{
    public void run()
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
    }
}

class PaymentProcessing extends Thread
{
    public void run()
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
    }
}

class RatingSystem extends Thread
{
    public void run()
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
    }
}

public class OlaRidingAppUsingExtendingThreadClass
{
    public static void main(String[] args) throws InterruptedException
    {
        RideRequest ride = new RideRequest();
        DriverAssignment driver = new DriverAssignment();
        FareCalculation fare = new FareCalculation();
        LiveTracking tracking = new LiveTracking();
        PaymentProcessing payment = new PaymentProcessing();
        RatingSystem rating = new RatingSystem();

        ride.start();
        fare.start();

        ride.join();

        driver.start();
        driver.join();

        fare.join();

        tracking.start();
        tracking.join();

        payment.start();
        payment.join();

        rating.start();
        rating.join();
    }
}
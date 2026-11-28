package m_Inter_Thead_Communication;

class TrafficSignal
{
	private boolean green = false;
	
	public synchronized void waitForGreen()
	{
		try
		{
			String name = Thread.currentThread().getName();
			IO.println(name+ " is waiting for GREEN signal...");
				
			while(!green)
			{
				wait();
			}
			
			IO.println(name+" received GREEN signal");
			IO.println(name+" is crossing the signal");
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	public synchronized void changeSignal()
	{
		IO.println("Traffic Controller is changing the signal...");
		
		green = true;
		
		IO.println("Signal changed to GREEN");
		
		notifyAll();	
		
		IO.println("All vehicles are notified...");	
	}
}

class Vehicle extends Thread
{
	TrafficSignal signal;
	
	public Vehicle(TrafficSignal signal, String name)
	{
		super(name);
		this.signal = signal;
	}
	
	@Override
	public void run()
	{
		signal.waitForGreen();
	}
}

public class TrafficVehiclesAndSignalController 
{
	public static void main(String[] args) 
	{
		TrafficSignal signal = new TrafficSignal();
		
		Vehicle car = new Vehicle(signal, "Car");
		Vehicle bus = new Vehicle(signal, "Bus");
		Vehicle bike = new Vehicle(signal, "Bike");
		
		car.start();
		bus.start();
		bike.start();
		
		try
		{
			Thread.sleep(2000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		Thread signalController = new Thread()
		{
			@Override
			public void run()
			{
				signal.changeSignal();
			}
		};
		
		signalController.start();		
	}
}
package c_com.multiThreading.usingRunnable_Interface;

//Approach-1 : Implementing Runnable Interface

class PlacementBatch implements Runnable
{
	@Override
	public void run() 
	{
		String name = Thread.currentThread().getName();
		IO.println("Runnable interface thread name is : "+name);
	}
}


//Approach-2 : Extending Thread Class
class RegularBatch extends Thread
{
	@Override
	public void run() 
	{
		String name = Thread.currentThread().getName();
		IO.println("Thread class thread name is : "+name);
	}
}

public class UsingBoth_ImplementsRunnable_And_ExtendsThreadProgram02 
{
	public static void main(String[] args) 
	{
		String name = Thread.currentThread().getName();
		IO.println("Main class thread name is : "+name);
		
		Runnable placement = new PlacementBatch();
		Thread place = new Thread(placement, "Placement Batch");
		
		RegularBatch regular = new RegularBatch();
		
		place.start();
		
		regular.setName("Regular Batch");
		regular.start();	
	}
}

package c_com.multiThreading.usingRunnable_Interface;

// Anonymous Inner Class by Using Thread Class Constructor
public class AnonymousInnerClassUsingTheadClassConstructor 
{
	public static void main(String[] args) 
	{
		Thread t1 = new Thread(new Runnable() 
		{
			@Override
			public void run() 
			{
				String name = Thread.currentThread().getName();
				IO.println("Current Thread name is : "+name);
			}
		}, "Child-2");
		
		t1.start();
	}
}

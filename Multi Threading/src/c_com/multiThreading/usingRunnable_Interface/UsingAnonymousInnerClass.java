package c_com.multiThreading.usingRunnable_Interface;

//Runnable interface by using Anonymous inner class :

public class UsingAnonymousInnerClass {

	public static void main(String[] args) 
	{
		Runnable r1 = new Runnable()
		{
			@Override
			public void run()
			{
				String name = Thread.currentThread().getName();
				IO.println("Current Thread name is: "+name);
			}
		};
		
		Thread t1 = new Thread(r1, "Child-1");
		t1.start();
	}
}

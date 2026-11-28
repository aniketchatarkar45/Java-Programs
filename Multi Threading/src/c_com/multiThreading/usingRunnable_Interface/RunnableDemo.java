package c_com.multiThreading.usingRunnable_Interface;

class Test implements Runnable
{
	@Override
	public void run() 
	{
		String name = Thread.currentThread().getName();
		IO.println(name+" thread is running...");
	}
}

public class RunnableDemo 
{
	public static void main(String[] args) 
	{
		IO.println("Main method started...");
		
//		Test t = new Test();
		
		Thread t1 = new Thread(new Test());
		t1.start();
		
		IO.println("Main method ended!!!");
	}
}

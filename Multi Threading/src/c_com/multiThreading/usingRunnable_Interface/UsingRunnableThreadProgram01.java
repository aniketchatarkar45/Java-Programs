package c_com.multiThreading.usingRunnable_Interface;

class MyThread implements Runnable
{
	@Override
	public void run() 
	{
//		String name = Thread.currentThread().getName();
//		IO.println("Name : "+name);
	}
}

public class UsingRunnableThreadProgram01 
{
	public static void main(String[] args) 
	{		
		Runnable r1 = new MyThread();
		
		Thread t1 = new Thread(r1, "Child-1");
		
		t1.start();
	}
}

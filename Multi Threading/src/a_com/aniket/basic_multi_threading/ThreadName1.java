package a_com.aniket.basic_multi_threading;

class DoStuff extends Thread
{
	@Override
	public void run()
	{
		String threadName = Thread.currentThread().getName();   //By-default Thread name is like., thread-0, thread-1 ...
		IO.println("Current thread name is: "+threadName);
	}
}

public class ThreadName1 
{
	public static void main(String[] args) 
	{
		String threadName = Thread.currentThread().getName();
		IO.println("Current thread name is: "+threadName);
		
		DoStuff s1 = new DoStuff();
		DoStuff s2 = new DoStuff();
		DoStuff s3 = new DoStuff();
		
		s1.start();
		s2.start();
		s3.start();
	}
}

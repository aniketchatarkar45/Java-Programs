package a_com.aniket.basic_multi_threading;

//Q : How to set User-Defined Name for thread

class Demo extends Thread
{
	@Override
	public void run()
	{
		Thread t = Thread.currentThread();
		IO.println("Child thread name is: "+t.getName());
		IO.println("New Method for thread id (child) : "+t.threadId());
		
//		IO.println("Child thread id is: "+t.getId());  //Deprecated method for fetching thread ID.
	}
}

public class ThreadName2
{
	public static void main(String[] args) 
	{
		Thread t = Thread.currentThread();
		
		Demo d1 = new Demo();
		Demo d2 = new Demo();
		
		d1.setName("Child1");
		d2.setName("Cild2");
		
		d1.start();
		d2.start();
		
		IO.println("Current thread name: "+t.getName());
		IO.println("New Method for thread id (main) : "+t.threadId());
		
//		IO.println("Main thread id is: "+t.getId());  //Deprecated method for fetching thread ID.
	}
}

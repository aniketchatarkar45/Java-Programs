package n_com.threadGroup;

//WAP to assign different threads which are runing into a particular group.

class Test implements Runnable
{
	@Override
	public void run()
	{
		String name = Thread.currentThread().getName();
		IO.println("Child thread Name is :"+name);

		try
		{
			Thread.sleep(500);
		}
		catch(InterruptedException e) {}	
	}
}

public class ThreadGroupDemo2 
{
	public static void main(String[] args)
	{
		ThreadGroup group = new ThreadGroup("Batch 59");

		Test test = new Test();

		Thread t1 = new Thread(group, test, "Child1");
		Thread t2 = new Thread(group, test, "Child2");
		Thread t3 = new Thread(group, test, "Child3");
		Thread t4 = new Thread(group, test, "Child4");

		t1.start(); t2.start(); t3.start(); t4.start();
		
		IO.println("Group Name is :"+group.getName());
		IO.println("Active threads :"+group.activeCount());
	}
}
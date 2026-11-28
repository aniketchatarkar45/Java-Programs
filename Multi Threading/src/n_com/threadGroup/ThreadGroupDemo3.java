package n_com.threadGroup;

//WAP to show how to assign different groups to different threads :

class Tatkal implements Runnable
{
	@Override
	public void run() 
	{	
		String name = Thread.currentThread().getName();
		String groupName = Thread.currentThread().getThreadGroup().getName();
		IO.println(name+" has booked the ticket from "+groupName);
	}
}

class General implements Runnable
{
	@Override
	public void run() 
	{	
		String name = Thread.currentThread().getName();
		String groupName = Thread.currentThread().getThreadGroup().getName();
		IO.println(name+" has booked the ticket from "+groupName);
	}
}

public class ThreadGroupDemo3 
{
	public void main(String[] args)
	{
		ThreadGroup tatkalGroup = new ThreadGroup("Tatkal Group");
		ThreadGroup generalGroup = new ThreadGroup("General Group");
	
		
		Tatkal obj1 = new Tatkal();
		General obj2 = new General();
		
		Thread t1 = new Thread(tatkalGroup, obj1, "Scott");
		Thread t2 = new Thread(generalGroup, obj2, "Alen");
		
		t1.start();
		t2.start();
	}
}

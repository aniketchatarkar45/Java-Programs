package n_com.threadGroup;

//WAP to show that main thread is running under main group :

public class ThreadGroupDemo1 
{
	public static void main(String[] args)
	{
		Thread t = Thread.currentThread();

		IO.println("Current thread name is :"+t.getName());
		IO.println("Current thread group name is :"+t.getThreadGroup().getName());
	}
}

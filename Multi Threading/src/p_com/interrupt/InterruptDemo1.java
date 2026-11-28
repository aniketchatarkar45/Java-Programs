package p_com.interrupt;

class Test implements Runnable
{
	@Override
	public void run()
	{
		boolean isInterrupted = Thread.currentThread().isInterrupted();

		IO.println("Is Thread Interrupted : " + isInterrupted);

		for(int i = 1; i <= 10; i++)
		{
			IO.println("i value is : " + i);
		}
	}
}


public class InterruptDemo1
{
	public static void main(String[] args)
	{
		Thread t1 = new Thread(new Test());

		t1.start();

		// main thread is interrupting child thread
		t1.interrupt();
	}
}

/* 
 * Note : In the above program main thread is interrupting child thread so interrupt flag value will become true, now
once the child thread(in this program) will go into sleeping OR waiting state then child thread
will throw InterruptedException and interrupt flag value will become false
 */

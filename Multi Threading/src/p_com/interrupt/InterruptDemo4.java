package p_com.interrupt;

public class InterruptDemo4
{
	public static void main(String[] args)
	{
		Thread t1 = new Thread(new MyRunnable(), "Child 1");

		t1.start();

		try
		{
			Thread.sleep(8000);
		}
		catch(InterruptedException e)
		{
			
		}

		t1.interrupt();
	}
}


class MyRunnable implements Runnable
{
	@Override
	public synchronized void run()
	{
		Thread t = Thread.currentThread();

		try
		{
			IO.println("Thread is interrupted");

			while(!t.isInterrupted())
			{
				IO.println(t.getName() +
						" thread is running by acquiring the lock");

				Thread.sleep(2000);
			}
		}
		catch(InterruptedException e)
		{
			
		}
		finally
		{
			IO.println("All resources are closed");
		}
	}
}

package r_com.volatile_keyword;

class SharedData
{
	private volatile boolean flag = false;

	public void startThread()
	{
		// Writer thread
		Thread writer = new Thread(() ->
		{
			try
			{
				IO.println("Writer thread started");

				Thread.sleep(5000);
				// Writer thread goes into TIMED_WAITING state

				this.flag = true;

				IO.println("Writer thread made the flag value as true");
			}
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
		});

		// Reader thread
		Thread reader = new Thread(() ->
		{
			IO.println("Reader thread started !!!");

			while(!flag)
			{
				// Keep checking flag
			}

			IO.println("Reader thread got the updated value");
		});

		writer.start();
		reader.start();
	}
}


public class VolatileExample
{
	public static void main(String[] args)
	{
		new SharedData().startThread();
	}
}
package q_com.deadlock;

public class DeadlockExample1
{
	public static void main(String[] args)
	{
		String resource1 = new String("Ameerpet");   // R1
		String resource2 = new String("S R Nagar");  // R2

		// Thread 1 tries to lock resource1 first, then resource2
		Thread t1 = new Thread()
		{
			@Override
			public void run()
			{
				synchronized(resource1)
				{
					System.out.println("Thread 1: locked resource 1");

					try
					{
						Thread.sleep(1000);
					}
					catch(Exception e)
					{
					}

					// Thread 1 waits for resource2
					synchronized(resource2)
					{
						System.out.println("Thread 1: locked resource 2");
					}
				}
			}
		};

		// Thread 2 tries to lock resource2 first, then resource1
		Thread t2 = new Thread()
		{
			@Override
			public void run()
			{
				synchronized(resource2)
				{
					System.out.println("Thread 2: locked resource 2");

					try
					{
						Thread.sleep(1000);
					}
					catch(Exception e)
					{
					}

					// Thread 2 waits for resource1
					synchronized(resource1)
					{
						System.out.println("Thread 2: locked resource 1");
					}
				}
			}
		};

		t1.start();
		t2.start();
	}
}

package o_com.daemon_thread;

public class DaemonThreadDemo1 {

	public static void main(String[] args) {
		IO.println("Main thread started...");
		
		Thread daemonThread = new Thread(() ->
		{
			while(true)
			{
				IO.println("Daemon Thread is running...");
				
				try
				{
					Thread.sleep(2000);
				}
				catch(InterruptedException e)
				{
					e.printStackTrace();
				}
			}
		});
		
		daemonThread.setDaemon(true);
		daemonThread.start();
		
		
		Thread userThread = new Thread(()->
		{
			for(int i=1; i<=20; i++)
			{
				IO.println("User Thread is running "+i+" times");
				
				try
				{
					Thread.sleep(1500);
				}
				catch(InterruptedException e)
				{
					e.printStackTrace();
				}
			}
		});
		
		userThread.start();
		
		IO.println("Main Thread ended.");
	}
}

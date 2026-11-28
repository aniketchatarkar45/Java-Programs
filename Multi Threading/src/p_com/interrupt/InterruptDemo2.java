package p_com.interrupt;

class Interrupt extends Thread
{
	@Override
	public void run()
	{
		boolean isInterrupted = Thread.currentThread().isInterrupted();

		IO.println("Is thread Interrupted : " + isInterrupted);

		for(int i = 1; i <= 5; i++)
		{
			IO.println(i);
		}
		
		try
		{
			Thread.sleep(5000);
			// If interrupted while sleeping:
			// interrupt flag becomes false + InterruptedException
		}
		catch(InterruptedException e)
		{
			IO.println("Thread has Interrupted");

			Thread.currentThread().interrupt();
			// interrupt flag becomes true again
		}
	}
}


public class InterruptDemo2
{
	public static void main(String[] args)
	{
		Interrupt it = new Interrupt();

		it.start();

		// main thread is interrupting the child thread
		it.interrupt();
	}
}

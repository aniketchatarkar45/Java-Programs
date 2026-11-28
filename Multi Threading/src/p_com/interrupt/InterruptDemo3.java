package p_com.interrupt;

class Interruptt extends Thread
{
	@Override
	public void run()
	{
		for(int i = 1; i <= 5; i++)
		{
			boolean isInterrupted = Thread.currentThread().isInterrupted();

			IO.println("Is thread Interrupted : " + isInterrupted);

			try
			{
				System.out.println(i);

				Thread.sleep(5000);
			}
			catch(InterruptedException e)
			{
				IO.println("Thread has Interrupted");

				Thread.currentThread().interrupt();
			}
		}
	}
}


public class InterruptDemo3
{
	public static void main(String[] args)
	{
		Interruptt it = new Interruptt();

		it.start();

		it.interrupt();
	}
}
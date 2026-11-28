package e_com.join;

public class DeadlockSituationUsingJoin 
{
	public static void main(String[] args) 
	{
		IO.println("Main Thread Started...");
		
		Thread t = Thread.currentThread();
		
		for(int i=1; i<=10; i++)
		{
			IO.println(i+" by "+t.getName()+" Thread");
			
			try
			{
				t.join();  //here MAIN Thread is waiting for MAIN Thread to complete, so here DeadLock is Occured.
			} 
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
		}
		
		IO.println("Main Thread Ended!!!");
	}
}

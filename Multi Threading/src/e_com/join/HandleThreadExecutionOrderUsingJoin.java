package e_com.join;

class Alpha extends Thread
{
	@Override
	public void run()
	{
		String name = Thread.currentThread().getName();
		IO.println(name+" Thread started...");
		
		Beta b1 = new Beta();
		b1.setName("BETA");
		b1.start();
		
		try
		{
			b1.join();   //ALPHA Thread will wait till the execution of BETA Thread.
			IO.println(name+" Thread wake up..");
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		for(int i=1; i<=10; i++)
		{
			IO.println(i+" by "+name+" Thread");
		}
		
		IO.println(name+" Thread ended!!!");
	}
}

class Beta extends Thread
{
	@Override
	public void run()
	{
		String name = Thread.currentThread().getName();
		IO.println(name+" Thread started...");
		
		for(int i=1; i<=10; i++)
		{
			IO.println(i+" by "+name+" Thread");
		}
		
		IO.println(name+" Thread ended!!!");
	}
}

public class HandleThreadExecutionOrderUsingJoin
{
	public static void main(String[] args) 
	{
		IO.println("MAIN Thread started...");
		
		Alpha a1 = new Alpha();
		a1.setName("ALPHA");
		a1.start();
		
		try
		{
			a1.join(); //MAIN Thread will wait till the complete execution of ALPHA Thread.
			IO.println("MAIN Thread wake up..");
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		for(int i=1; i<=10; i++)
		{
			IO.println(i+" by MAIn Thread");
		}
		
		IO.println("MAIN Thread ended!!!");
	}
}

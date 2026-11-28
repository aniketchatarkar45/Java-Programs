package m_Inter_Thead_Communication;

class SwimmingPool
{
	private int currentSwimmers = 0;
	private int capacity = 2;
	
	public synchronized void enterPool()
	{
		try
		{
			String name = Thread.currentThread().getName();
			
			IO.println(name+" is trying to enter the swimming pool");
			
			while(currentSwimmers >= capacity)
			{
				IO.println("Swimming pool is full. "+name+" is waiting...");
				
				wait();
			}
			
			currentSwimmers++;
			
			IO.println(name+" entered the swimming pool");
			
			IO.println("Current swimmers: "+this.currentSwimmers);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	public synchronized void leavPool()
	{
		IO.println("Pool Manager: One swimmer has left the pool");
		
		currentSwimmers--;
		
		IO.println("Available space: "+this.currentSwimmers);
		
		notify();
	}	
}

class Swimmer implements Runnable
{
	SwimmingPool pool;
	
	public Swimmer(SwimmingPool pool)
	{
		this.pool = pool;
	}
	
	@Override
	public void run() 
	{
		pool.enterPool();
	}
}

class PoolManager implements Runnable
{
	SwimmingPool pool;
	
	public PoolManager(SwimmingPool pool)
	{
		this.pool = pool;
	}
	
	@Override
	public void run()
	{
		pool.leavPool();
	}
}

public class SwimmingPoolSystem 
{
	public static void main(String[] args) 
	{
		SwimmingPool pool = new SwimmingPool();
		
		Swimmer swimmer = new Swimmer(pool);
		PoolManager manager = new PoolManager(pool);
		
		Thread swimmer1 = new Thread(swimmer, "Swimmer-1");
		Thread swimmer2 = new Thread(swimmer, "Swimmer-2");
		Thread swimmer3 = new Thread(swimmer, "Swimmer-3");
		
		Thread poolManager = new Thread(manager, "Pool-Manager");
		
		swimmer1.start();
		swimmer2.start();
		swimmer3.start();
		
		try
		{
			Thread.sleep(2000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		poolManager.start();		
	}
}

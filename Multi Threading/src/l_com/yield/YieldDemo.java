package l_com.yield;

class Test implements Runnable
{
	@Override
	public void run()
	{
		String name = Thread.currentThread().getName();
		
		for(int i=1; i<=10; i++)
		{
			IO.println(i+" by "+name+" thread");
			
			if(name.equals("child1"))
			{
				Thread.yield();   //give the change to child2 thread
			}
		}
	}
}

public class YieldDemo 
{
	public static void main(String[] args) 
	{
		Test test = new Test();
		
		Thread t1 = new Thread(test, "child1");
		Thread t2 = new Thread(test, "child2");
		
		t1.start();
		t2.start();
		
	}
}

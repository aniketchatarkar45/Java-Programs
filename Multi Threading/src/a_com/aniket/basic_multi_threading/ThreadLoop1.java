package a_com.aniket.basic_multi_threading;


class MyThread extends Thread
{
	@Override
	public void run()
	{
		String name = Thread.currentThread().getName();
		
		for(int i=1; i<=100; i=i+2)
		{
			IO.println(i+" by "+name);
		}
	}
}

public class ThreadLoop1 
{
	public static void main(String[] args)
	{
		MyThread t1 = new MyThread();
		t1.start();
		
		try {
			t1.join();
		} 
		catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		for(int i=2; i<=100; i+=2)
		{
			IO.println(i+" by "+Thread.currentThread().getName());
		}
		
	}
}

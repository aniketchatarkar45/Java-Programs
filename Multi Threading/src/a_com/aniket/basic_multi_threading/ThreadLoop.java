package a_com.aniket.basic_multi_threading;

class Sample extends Thread
{
	@Override
	public void run()
	{
		String name = Thread.currentThread().getName();
		
		for(int i=1; i<=10; i++)
		{
			IO.println(i+" by "+name+" thread");
		}
	}
}

public class ThreadLoop 
{
	public static void main(String[] args) 
	{
		Sample s1 = new Sample();
		s1.start();
		
		String name = Thread.currentThread().getName();
		
		for(int i=1; i<=10; i++)
		{
			IO.println(i+" by "+name+" thread!!!");
		}
		
		int i=1;
		
		do 
		{
			IO.println("Java Multithreading");
			i++;
		} 
		while(i<=10);
	}
}

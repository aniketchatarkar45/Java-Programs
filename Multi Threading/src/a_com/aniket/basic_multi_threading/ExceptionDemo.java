package a_com.aniket.basic_multi_threading;

class Foo extends Thread
{
	@Override
	public void run()
	{
		String name = Thread.currentThread().getName();
		IO.println("Current thread name is: "+name);
	}
}

public class ExceptionDemo 
{
	public static void main(String[] args) 
	{
		IO.println("Main Thread Started!!");
		
		String name = Thread.currentThread().getName();
		IO.println("Current thread name is: "+name);
		
		Foo f = new Foo();
		f.start();
		
		IO.println(10/0);  //After this line remaining part will not execute by this Main thread, but Child thread (thread-0) happily execute
		
		IO.println("Main Thread Ended!!");
	}
}

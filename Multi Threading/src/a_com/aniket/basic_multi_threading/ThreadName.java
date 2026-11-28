package a_com.aniket.basic_multi_threading;

public class ThreadName
{
	public static void main(String[] args)
	{
		Thread t = Thread.currentThread();
		IO.println("Current thread name is :"+t.getName()); //main

		//OR (using Method chaining)

		String name = Thread.currentThread().getName();
		IO.println("Running thread name is :"+name); //main
	}
}
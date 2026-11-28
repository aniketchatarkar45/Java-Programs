package c_com.multiThreading.usingRunnable_Interface;

//Runnable by using Lambda :

public class UsingLambda 
{
	public static void main(String[] args) 
	{
		Runnable r1 = () ->
		{
			String name = Thread.currentThread().getName();
			IO.println("Current Thread name is : "+name);
		};
		
		Thread t1 = new Thread(r1, "Child-3");
		t1.start();
	}
}

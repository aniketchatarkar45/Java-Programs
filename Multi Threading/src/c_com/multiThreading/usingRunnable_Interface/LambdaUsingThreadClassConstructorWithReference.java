package c_com.multiThreading.usingRunnable_Interface;

// Lambda Using Thread Class Constructor With Reference :

public class LambdaUsingThreadClassConstructorWithReference 
{
	public static void main(String[] args) 
	{	
		//With Reference
		Thread t1 = new Thread(() -> IO.println("Current Thread name is: "+Thread.currentThread().getName()), "Child-4");
		t1.start();
	}
}

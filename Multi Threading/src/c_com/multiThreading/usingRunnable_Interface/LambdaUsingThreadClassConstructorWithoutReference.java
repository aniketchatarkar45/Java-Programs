package c_com.multiThreading.usingRunnable_Interface;

// Lambda Using Thread Class Constructor Without Reference :

public class LambdaUsingThreadClassConstructorWithoutReference 
{
	public static void main(String[] args) 
	{
		//Without Reference 
		new Thread(() -> IO.println("Current Thread name is : "+ Thread.currentThread().getName()), "Child-5").start();;
	}
}

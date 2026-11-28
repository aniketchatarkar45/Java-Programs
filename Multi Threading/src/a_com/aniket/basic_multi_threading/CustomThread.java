package a_com.aniket.basic_multi_threading;

class UserThread extends Thread
{
	@Override
	public void run()
	{
		IO.println("child thread is running");
	}
}

public class CustomThread 
{
	
	public static void main(String[] args) throws InterruptedException 
	{
		IO.println("Main Method Started!!");
		
		UserThread ut = new UserThread();
		ut.start();
		
		IO.println("Main Method Ended!!");
	}
}

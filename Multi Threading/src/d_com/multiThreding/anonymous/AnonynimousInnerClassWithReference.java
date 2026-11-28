package d_com.multiThreding.anonymous;

public class AnonynimousInnerClassWithReference 
{
	public static void main(String[] args) 
	{
		Thread t1 = new Thread()
		{
			@Override
			public void run()
			{
				String name = Thread.currentThread().getName();
				IO.println("Running (child) Thread name is: "+name);   //thread-0
			}
		};
		
		t1.start();
		
		
		String name = Thread.currentThread().getName();
		IO.println("current Thread name is: "+name);       //main
	}
}

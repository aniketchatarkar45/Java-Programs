package d_com.multiThreding.anonymous;

public class AnonynimousInnerClassWithoutReference 
{
	public static void main(String[] args)
	{
		new Thread()
		{
			@Override
			public void run()
			{
				String name = Thread.currentThread().getName();
				IO.println("Running Thread name is: "+name);   //Thread-0
			}
		}.start();
	}
}

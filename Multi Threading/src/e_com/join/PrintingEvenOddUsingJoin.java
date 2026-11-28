package e_com.join;

//As we know while working with Multiple threads output is not predictable, but using join() we can handle the execution of Thread.

public class PrintingEvenOddUsingJoin 
{
	public static void main(String []args)
	{
		IO.println("main Thread started...");
		
		//Even Thread created using anonymous inner class
		Thread even = new Thread()
		{			
			@Override
			public void run()
			{
				String name = Thread.currentThread().getName();
				
				IO.println(name+" Thread started...");
				
				for(int i=2; i<=10; i=i+2)
				{
					IO.println(i+" by "+name+" Thread");
				}
				
				IO.println(name+" Thread ended!!!");
			}
		};
		
		//Odd Thread created using anonymous inner class
		Thread odd = new Thread()
		{			
			@Override
			public void run()
			{
				String name = Thread.currentThread().getName();
				
				IO.println(name+" Thread started...");
				
				for(int i=1; i<=10; i=i+2)
				{
					IO.println(i+" by "+name+" Thread");
				}
				
				IO.println(name+" Thread ended!!!");
			}
		};
		
		even.start();
		even.setName("EVEN");
	
		try 
		{
			even.join();  //here main Thread will wait till the execution of EVEN Thread completely.
			IO.println("main Thread wake up");  //main thread WAKE up here after EVEN Thread completed.
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}

		odd.start();
		odd.setName("ODD");
		
		try
		{
			odd.join(); //here MAIN Thread will wait till the execution of ODD Thread.
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
		IO.println("main Thread ended!!!");   //this line always the last line of the program.
	}
}

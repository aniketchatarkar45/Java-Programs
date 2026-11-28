package c_com.multiThreading.usingRunnable_Interface;

class Tatkal implements Runnable
{
	@Override
	public void run()
	{
		String name = Thread.currentThread().getName();
		IO.println(name+" has booked the ticket under Tatkal Scheme...");
	}
}

class PremiumTatkal implements Runnable
{
	@Override
	public void run()
	{
		String name = Thread.currentThread().getName();
		IO.println(name+" has booked the ticket under PremiumTatkal Scheme...");
	}
}

public class AssigningTarget 
{
	public static void main(String[] args) 
	{
		Tatkal tatkal = new Tatkal();
		PremiumTatkal premium = new PremiumTatkal();
		
		Thread scott = new Thread(tatkal, "MR SCOTT");
		Thread alen = new Thread(premium, "MR ALEN");
		
		scott.start();
		alen.start();
	}
}

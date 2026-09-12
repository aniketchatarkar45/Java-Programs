package com.aniket.anonymous_inner_class;

abstract class Laptop
{
	public abstract void Power();
	
	public abstract void camera();
}

public class AnonymousDemo1 
{
	public static void main(String[] args)
	{
		Laptop hp = new Laptop()
		{
			@Override
			public void Power() 
			{
				IO.println("HP Laptop PowerKey");
			}

			@Override
			public void camera() 
			{
				IO.println("HP Laptop Camera");
			}	
		};
		hp.Power();
		hp.camera();
		
		
		Laptop dell = new Laptop()
		{

			@Override
			public void Power() 
			{
				IO.println("Dell Laptop PowerKey");
			}

			@Override
			public void camera() 
			{
				IO.println("Dell Laptop Camera");
			}	
		};
		dell.Power();
		dell.camera();
	}
}

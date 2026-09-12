package com.aniket.fi;

@FunctionalInterface
interface Callable
{
	void call();
	
	public static void videoCall()
	{
		IO.println("Make Video Call");
	}
}

class NormalCall implements Callable
{
	@Override
	public void call()
	{
		IO.println("Make a Call");
	}
}


public class FunctionalInterfaceDemo1 
{
	public static void main(String[] args) 
	{
		new NormalCall().call();	
	}	
}

package com.aniket.loose_coupling;

public class Jio implements Sim {

	@Override
	public void call() 
	{
		IO.println("JIO SIM Making call");
	}

	@Override
	public void disconnect() 
	{
		IO.println("JIO SIM Disconnecting call");
	}
}

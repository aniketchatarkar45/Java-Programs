package com.aniket.loose_coupling;

public class Airtel implements Sim {

	@Override
	public void call() 
	{
		IO.println("Airtel SIM Making call");
	}

	@Override
	public void disconnect() 
	{
		IO.println("Airtel SIM Disconnecting call");
	}
}

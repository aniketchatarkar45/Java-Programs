package com.aniket.loose_coupling;

public class BSNL implements Sim {

	@Override
	public void call() 
	{
		IO.println("BSNL SIM Making call");
	}

	@Override
	public void disconnect() 
	{
		IO.println("BSNL SIM Disconnecting call");
	}

}

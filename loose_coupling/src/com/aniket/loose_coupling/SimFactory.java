package com.aniket.loose_coupling;

public class SimFactory 
{
	public static void creatingSim(Sim ...sims)
	{
		for(Sim sim : sims)
		{
			sim.call();
			sim.disconnect();
		}
	}
}

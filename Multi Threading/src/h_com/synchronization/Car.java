package h_com.synchronization;

public class Car implements Runnable 
{
	String name;
	PetrolPump p;
	
	public Car(String name, PetrolPump p)
	{
		this.name = name;
		this.p = p;
	}
	
	@Override
	public void run() 
	{
		p.refillCar(name);
	}
}

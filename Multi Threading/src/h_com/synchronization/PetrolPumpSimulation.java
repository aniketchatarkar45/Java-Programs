package h_com.synchronization;

import java.util.Scanner;

public class PetrolPumpSimulation {
	public static void main(String[] args) throws InterruptedException 
	{
		Scanner sc = new Scanner(System.in);
		PetrolPump p = new PetrolPump();
		
		int totalCars = 3;
		
		IO.println("Total Cars : "+totalCars);
		
		
		Car cars[] = new Car[totalCars];
	
		
		for(int i=0; i<totalCars; i++)
		{
			IO.println("Enter "+(i+1)+" car : ");
			String carName = sc.nextLine();
			
			cars[i]= new Car(carName,p);		
		}
		
		Thread []threads = new Thread[cars.length];
		
		for(int i=0; i<threads.length; i++)
		{
			threads[i] = new Thread(cars[i]);
		}
		
		for(Thread t : threads)
		{
			
			t.start();
			t.join();
		}
		
		sc.close();
	}
}

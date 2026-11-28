package f_com.DrawbacksOfMultithreading;

//this program will provide wrong Output.

class Client implements Runnable
{
	int availableSeat = 1;
	int wantedSeat;
	
	public Client(int wantedSeat)
	{
		this.wantedSeat = wantedSeat;
	}
	
	@Override
	public void run() 
	{
		String name = null;
		
		if(wantedSeat <= availableSeat)
		{
			name = Thread.currentThread().getName();
			IO.println(wantedSeat+" berth is booked by "+name);
			
			availableSeat = availableSeat - wantedSeat;
			
			IO.println("Available Seat: "+availableSeat);
		}
		else
		{
			name = Thread.currentThread().getName();
			System.err.println("Sorry MR. "+name+" berth is not available");
		}
	}
}

public class RailwayReservation  
{
	public static void main(String[] args)
	{
		Client client = new Client(1);
		
		Thread t1 = new Thread(client, "Scott");
		Thread t2 = new Thread(client, "Alen");
		
		t1.start();
		t2.start();
	}
}

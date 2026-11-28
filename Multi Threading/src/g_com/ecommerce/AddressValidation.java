package g_com.ecommerce;

public class AddressValidation extends Thread
{
	int pincode;
	String city;
	String state;
	
	public AddressValidation(int pincode, String city, String state)
	{
		this.pincode = pincode;
		this.city = city;
		this.state = state;
	}
	
	@Override
	public void run()
	{
		IO.println("Validating delivery address...");
		
		try
		{
			
			Thread.sleep(1500);
		
			if(pincode < 100000 || pincode > 999999|| city.isBlank() || state.isBlank())
			{
				throw new IllegalArgumentException("Invalid Address");
			}
			
			IO.println("Address validated!");
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		catch(IllegalArgumentException e)
		{
			System.err.println(e.getMessage());
		}
	}	
}

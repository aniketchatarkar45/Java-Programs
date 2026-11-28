package g_com.ecommerce;

public class UserVerification extends Thread
{
	String username;
	String mailID;
	
	public UserVerification(String username, String mailID)
	{
		this.username = username;
		this.mailID = mailID;
	}
	
	@Override
	public void run()
	{
		IO.println("Verifying user account...");
		
		try
		{
			Thread.sleep(1500);
			
			if(username.isEmpty() || mailID.isEmpty() || username.isBlank() || mailID.isBlank() || username.equals(" ") || mailID.equals(" "))
			{
				throw new IllegalArgumentException("Invalid Username OR Mail Id !!");
			}
			
			IO.println("User verified!");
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

package e_com.join;

class BalanceCheck extends Thread
{
	@Override
	public void run()
	{
		IO.println("Varifying the sufficient balance...");
		
		try 
		{
			Thread.sleep(1000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
		
		IO.println("Sufficient balance available");
	}
}

class OTPvarification extends Thread
{
	@Override
	public void run()
	{
		IO.println("OTP Varifying progress...");
		
		try 
		{
			Thread.sleep(1000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
		
		IO.println("OTP varified...");
	}
}

public class AmountTransferStatusUsingJoin 
{
	public static void main(String[] args) throws InterruptedException 
	{
		IO.println("Amount transfer progress initiated...");
		
		BalanceCheck bal = new BalanceCheck();
		OTPvarification otp = new OTPvarification();
		
		bal.start();
		otp.start();
		
		bal.join();
		otp.join();
		
		IO.println("Amount transfer successfully..."); //this line must be printed on last line
	}
}

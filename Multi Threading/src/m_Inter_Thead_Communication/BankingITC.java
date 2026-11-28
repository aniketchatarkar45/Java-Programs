package m_Inter_Thead_Communication;

class Account
{
    private int balance = 0; 

    public synchronized void withdraw(int amount)
    {
        try
        {
            while(balance < amount)
            {
                IO.println("Insufficient balance. Please wait for deposit.");

                wait();
            }      

            this.balance = this.balance - amount;
            IO.println("\nAmount withdrawn: "+amount);
            IO.println("Remaining balance: "+this.balance);       
        }
        catch(InterruptedException e)
        {
            IO.println(e);
        }
    }

    public synchronized void deposit(int amount)
    {
        IO.println("\nAmount is being deposited...");

        this.balance = balance + amount;

        IO.println("Amount deposited: "+balance);

        notify();
    }
}

class Drawer extends Thread
{
    private Account account;   ////HAS-A Relational

    public Drawer(Account account)
    {
        this.account = account;
    }

    @Override
    public void run()
    {
        int []withdrawals = {100, 1500, 600, 2000};

        for(int withdrawAmt : withdrawals)
        {
            account.withdraw(withdrawAmt);

            try
			{
				Thread.sleep(1000);
			}
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
        }
    }
}

class Depositor extends Thread
{
    private Account account;    //HAS-A Relational

    public Depositor(Account account)
    {
        this.account = account;
    }

    @Override
    public void run()
    {
        int depositers[] = {200, 1000, 600, 2000, 5000}; 

        for(int depositAmt : depositers)
        {
            account.deposit(depositAmt);

            try
			{
				Thread.sleep(1000);
			}
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
        }
    }
}

public class BankingITC 
{
    public static void main(String[] args) 
    {
        Account acc = new Account();

        Drawer drawer = new Drawer(acc);
        Depositor depositer = new Depositor(acc);

        drawer.start();
        depositer.start();
    }
}


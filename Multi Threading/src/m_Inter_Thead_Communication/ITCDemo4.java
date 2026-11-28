package m_Inter_Thead_Communication;

class Customer
{
    private double balance = 10000;

    public synchronized void withdraw(double amount)
    {
        IO.println("Going for withdraw");

        if(amount > this.balance)
        {
            IO.println("Balance is low, Waiting for deposit");

            try
            {
                wait();

                IO.println("Got notification from Dad, going to withdraw");
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }

        this.balance -= amount;

        IO.println("Balance after Withdraw : " + this.balance);
    }

    public synchronized void deposit(double amount)
    {
        IO.println("Going for deposit");

        this.balance += amount;

        IO.println("After deposit, balance is : " + this.balance);

        notify();
    }
}

public class ITCDemo4
{
    public static void main(String[] args)
    {
        Customer c = new Customer();

        Thread son = new Thread()
        {
            @Override
            public void run()
            {
                c.withdraw(15000);
            }
        };

        son.start();

        Thread dad = new Thread()
        {
            @Override
            public void run()
            {
                c.deposit(18000);
            }
        };

        dad.start();
    }
}

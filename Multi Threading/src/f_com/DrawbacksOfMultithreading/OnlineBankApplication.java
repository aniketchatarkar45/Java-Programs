package f_com.DrawbacksOfMultithreading;

class Customer
{
    private double balance;

    public Customer(double balance)
    {
        this.balance = balance;
    }

    public synchronized void withdraw(double amount)
    {
        String name = Thread.currentThread().getName();

        if(amount <= this.balance)
        {
            IO.println(name + " has withdraw " + amount + " amount");
            balance -= amount;
        }
        else
        {
            System.err.println("Sorry " + name + " you have insufficient balance");
        }
    }
}

public class OnlineBankApplication
{
    public static void main(String[] args)
    {
        Customer c1 = new Customer(10000);

        // Lambda Approach
        Runnable r1 = () -> c1.withdraw(10000);

        Thread t1 = new Thread(r1, "Alen");
        Thread t2 = new Thread(r1, "Scott");

        t1.start();
        t2.start();
    }
}
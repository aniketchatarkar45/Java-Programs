package h_com.synchronization;

class Table
{
    public synchronized void printTable(int num)
    {
        for(int i = 1; i <= 10; i++)
        {
            IO.println(num + " X " + i + " = " + (num * i));

            try
            {
                Thread.sleep(1000);
            }
            catch(InterruptedException e)
            {
                System.err.println("Thread is interrupted !!!");
            }
        }

        IO.println("----------");
    }
}

public class MethodLevelSynchronization
{
    public static void main(String[] args)
    {
        Table obj = new Table();

        // Anonymous inner class
        Thread t1 = new Thread()
        {
            @Override
            public void run()
            {
                obj.printTable(5);
            }
        };

        // Anonymous inner class
        Thread t2 = new Thread()
        {
            @Override
            public void run()
            {
                obj.printTable(9);
            }
        };

        t1.start();
        t2.start();
    }
}

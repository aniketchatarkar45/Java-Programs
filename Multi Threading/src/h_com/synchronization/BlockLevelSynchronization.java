package h_com.synchronization;

class ThreadName
{
    public void printThreadName()
    {
        String name = Thread.currentThread().getName();

        IO.println("Running thread name is : " + name);

        synchronized(this)
        {
            for(int i = 1; i <= 10; i++)
            {
                IO.println(i + " by " + name + " thread");

                try
                {
                    Thread.sleep(1000);
                }
                catch(InterruptedException e)
                {
                    IO.println(name + " thread is interrupted");
                }
            }
        }

        IO.println(name + " thread has completed the task");
    }
}

public class BlockLevelSynchronization
{
    public static void main(String[] args)
    {
        ThreadName threadName = new ThreadName();

        Runnable r1 = () ->
        {
            threadName.printThreadName();
        };

        Thread t1 = new Thread(r1, "Child 1");
        Thread t2 = new Thread(r1, "Child 2");

        t1.start();
        t2.start();
    }
}
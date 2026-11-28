package j_com.static_synchronization;

class MyTable1
{
    public static void printTable(int num)
    {
        IO.println("Before synchronized block : " 
                   + Thread.currentThread().getName());

        synchronized(MyTable1.class)    //Taking the Lock from the class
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
                    e.printStackTrace();
                }
            }
        }

        IO.println("After synchronized block : " 
                   + Thread.currentThread().getName());
    }
}

public class Block_Level_StaticSynchronization
{
    public static void main(String[] args)
    {
        Thread t1 = new Thread()
        {
            @Override
            public void run()
            {
                MyTable1.printTable(5);
            }
        };

        Thread t2 = new Thread()
        {
            @Override
            public void run()
            {
                MyTable1.printTable(10);
            }
        };

        t1.start();
        t2.start();
    }
}
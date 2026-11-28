package j_com.static_synchronization;

class MyTable    //In static synchronization, the thread will take the lock from the class but not from the Object. [Every class has a lock]
{
    public static synchronized void printTable(int num)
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

        IO.println("==============");
    }
}

public class Class_Level_StaticSynchronization
{
    public static void main(String[] args)
    {
        Thread t1 = new Thread()
        {
            @Override
            public void run()
            {
                MyTable.printTable(5);
            }
        };

        Thread t2 = new Thread()
        {
            @Override
            public void run()
            {
                MyTable.printTable(10);
            }
        };

        //anonymous inner class
        Thread t3 = new Thread()
        {
            @Override
            public void run()
            {
                MyTable.printTable(15);
            }
        };

        //lambda
        Runnable r1 = () -> MyTable.printTable(20);
        Thread t4 = new Thread(r1);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}

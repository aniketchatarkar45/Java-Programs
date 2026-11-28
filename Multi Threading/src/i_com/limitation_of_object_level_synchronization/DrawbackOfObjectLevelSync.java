package i_com.limitation_of_object_level_synchronization;

// Note : From the bellow program it is clear that synchronization logic will not work with multiple objects.

class Table
{
    public synchronized void printTable(int num)
    {
        for(int i = 1; i <= 10; i++)
        {
            IO.println(num + " X " + i + " = " + (num * i));

            try
            {
                Thread.sleep(500);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }

        IO.println("==============");
    }
}

public class DrawbackOfObjectLevelSync
{
    public static void main(String[] args)
    {
        Table obj1 = new Table();  // Lock 1
        Table obj2 = new Table();  // Lock 2

        Thread t1 = new Thread()
        {
            @Override
            public void run()
            {
                obj1.printTable(5);  // Lock 1
            }
        };

        Thread t2 = new Thread()
        {
            @Override
            public void run()
            {
                obj1.printTable(9);  // Lock 1
            }
        };

        Thread t3 = new Thread()
        {
            @Override
            public void run()
            {
                obj2.printTable(12);  // Lock 2
            }
        };

        Thread t4 = new Thread()
        {
            @Override
            public void run()
            {
                obj2.printTable(18);  // Lock 2
            }
        };

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
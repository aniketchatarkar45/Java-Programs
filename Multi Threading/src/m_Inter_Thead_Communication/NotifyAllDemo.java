package m_Inter_Thead_Communication;

class Resource
{
    private boolean flag = false;

    public synchronized void waitMethod()
    {
        System.out.println("Wait");

        while(!flag)
        {
            try
            {
                System.out.println(Thread.currentThread().getName()
                        + " is waiting ... ");

                System.out.println(Thread.currentThread().getName()
                        + " is Waiting for Notification");

                wait();   //3 thread are wait here
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }

        System.out.println(Thread.currentThread().getName()
                + " thread completed !! ");
    }

    public synchronized void setMethod()
    {
        System.out.println("notifyAll");

        this.flag = true;

        System.out.println(Thread.currentThread().getName()
                + " has made flag value as true");

        notifyAll();
    }
}

public class NotifyAllDemo
{
    public static void main(String[] args)
    {
        Resource r1 = new Resource();

        Thread t1 = new Thread(() -> r1.waitMethod(), "Child1");
        Thread t2 = new Thread(() -> r1.waitMethod(), "Child2");
        Thread t3 = new Thread(() -> r1.waitMethod(), "Child3");

        t1.start();
        t3.start();
        t2.start();

        try
        {
            Thread.sleep(2000);
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }

        Thread setter = new Thread(() -> r1.setMethod(), "Setter_Thread");

        setter.start();
    }
}
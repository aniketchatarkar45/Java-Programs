package o_com.daemon_thread;

//main thread is already started by JVM so, We cannot make main thread as a daemon thread.

public class DaemonThreadDemo2
{
    public static void main(String[] args)
    {
        Thread t = Thread.currentThread();

        IO.println(t.isDaemon());   // false

        t.setDaemon(true);          // IllegalThreadStateException

        IO.println(t.isDaemon());
    }
}

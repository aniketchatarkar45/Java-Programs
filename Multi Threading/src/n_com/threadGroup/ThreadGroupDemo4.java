package n_com.threadGroup;

public class ThreadGroupDemo4 
{
	public static void main(String[] args)
	{
		Thread t = Thread.currentThread();
		
		IO.println(t);   // Thread[#3,main,5,main]
		
		t.setName("parent");
		t.setPriority(Thread.MAX_PRIORITY);
		IO.println(t);   //Thread[#3,parent,10,main]
	}
}

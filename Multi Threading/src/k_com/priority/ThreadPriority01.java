package k_com.priority;

public class ThreadPriority01 
{
	public static void main(String[] args) 
	{
		Thread t = Thread.currentThread();
		IO.println("Default Priority is : "+t.getPriority());
		t.setPriority(9);   //0 to 10
		IO.println("After modifying the Priority is : "+t.getPriority());
		
//		t.setPriority(15);  //java.lang.IllegalArgumentException
	}
}

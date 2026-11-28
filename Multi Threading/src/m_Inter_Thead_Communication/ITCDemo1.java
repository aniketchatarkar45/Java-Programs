package m_Inter_Thead_Communication;

public class ITCDemo1 {

	public static void main(String[] args)  throws InterruptedException
	{
		Object obj = new Object();
		
		obj.wait();   //java.lang.IllegalMoniterStateException
	}
}

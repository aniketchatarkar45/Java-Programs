package a_com.aniket.basic_multi_threading;

class Test extends Thread
{
	@Override
	public void run() 
	{
		IO.println("Child Thread Started!!");
		
		IO.println("Child Thread Ended!!");
	}
}

public class IsAliveDemo 
{
	public static void main(String[] args) 
	{
		IO.println("Main Thread Started!!");
		
		Test t1 = new Test();
		
		IO.println("Is child thread Alive? "+t1.isAlive());  //false
		t1.start();
		IO.println("Is child thread Alive? "+t1.isAlive());  //true
		
		IO.println("Main Thread Ended!!");
	}

}

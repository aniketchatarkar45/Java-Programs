package f_com.StringBuffer_StringBuilder;

public class PerformaceCheckBetween_StringBuilderAndStringBuffer {

	public static void main(String[] args) 
	{
		final int iteration = 1000000;

		long startTime = System.currentTimeMillis();

		StringBuffer sb1 = new StringBuffer("Java");
		
		for(int i =1; i <= iteration; i++)
		{
			sb1.append(" Technology");
		}
		
		long endTime = System.currentTimeMillis();

		System.out.println("Time taken by StringBuffer class is :"+(endTime - startTime+" ms"));

		System.out.println("-------------------------------------------------------");

		startTime = System.currentTimeMillis();

		StringBuilder sb2 = new StringBuilder("Java");
		for(int i =1; i <= iteration; i++)
		{
			sb2.append(" Technology");
		}
		
		endTime = System.currentTimeMillis();
		System.out.println("Time taken by StringBuilder class is :"+(endTime - startTime+" ms"));
	}
}

package f_com.StringBuffer_StringBuilder;

public class capacity_method_of_StringBuffer {

	public static void main(String[] args) 
	{
		StringBuffer sb1 = new StringBuffer();
		System.out.println(sb1.capacity()); //16

		StringBuffer sb2 = new StringBuffer("India"); //21 (16+5)
		System.out.println(sb2.capacity());

		sb2.append(" is great. It is in Asia"); //44 (21*2)+2 = 44
		System.out.println(sb2.capacity());
	}
}

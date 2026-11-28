package f_com.StringBuffer_StringBuilder;

public class reverse_method_of_StringBuffer {

	public static void main(String[] args) 
	{
		StringBuffer sb1=new StringBuffer("Hello");
		sb1.reverse();
		System.out.println(sb1); //olleH

		StringBuilder sb2=new StringBuilder("Java");
		sb2.reverse();
		System.out.println(sb2); //avaJ
	}
}

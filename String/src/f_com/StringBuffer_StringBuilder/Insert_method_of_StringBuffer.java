package f_com.StringBuffer_StringBuilder;

public class Insert_method_of_StringBuffer {

	public static void main(String[] args) 
	{
		StringBuffer sb1=new StringBuffer("Hello");
		sb1.insert(1,"JSE");
		System.out.println(sb1); //HJSEello

		StringBuilder sb2=new StringBuilder("Hello");
		sb2.insert(1,"JEE");
		System.out.println(sb2); //HJEEello
	}
}

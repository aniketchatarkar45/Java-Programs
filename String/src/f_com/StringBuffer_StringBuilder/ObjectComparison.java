package f_com.StringBuffer_StringBuilder;

public class ObjectComparison {

	public static void main(String[] args) 
	{
		StringBuilder sb1=new StringBuilder("Data"); //mutable
		sb1.append("Base");
		System.out.println(sb1); //DataBase

		StringBuffer sb2=new StringBuffer("Data"); //mutable
		sb2.append("Base");
		System.out.println(sb2);//DataBase

		String sb3 = new String("Data"); //immutable
		sb3.concat("Base");
		System.out.println(sb3); //Data
	}
}

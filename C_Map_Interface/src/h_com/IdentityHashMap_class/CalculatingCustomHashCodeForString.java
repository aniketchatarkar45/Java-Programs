package h_com.IdentityHashMap_class;

public class CalculatingCustomHashCodeForString {

	public static void main(String[] args) 
	{
		String str = "hyderabad";
		IO.println(customHashCode(str));
		IO.println(str.hashCode());
		IO.println(System.identityHashCode(str));
	}
	
	public static int customHashCode(String str)
	{
		int h = 0;
		
		for(int i=0; i<str.length(); i++) {
			h = 31 * h + str.charAt(i);
		}
		
		return h;
	}
}

package a_com.HashMap_class;

import java.util.HashMap;

public class HeterogeneousValues 
{
	public static void main(String args[])
	{
		HashMap<Object,Object> map = new HashMap<>();
		map.put(1,"Java");
		map.put(new String("NIT"),2);

		IO.println(map);
	}

}

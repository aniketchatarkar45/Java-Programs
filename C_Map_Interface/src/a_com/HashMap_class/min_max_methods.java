package a_com.HashMap_class;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

//Collections.min(Collection<E> coll) : Used to get the min value from the given Collection.
//Collections.max(Collection<E> coll) : : Used to get the max value from the given Collection.

public class min_max_methods {

	public static void main(String[] args) 
	{
		Map<String, Integer> flights = new HashMap<>();
		flights.put("Mumbai", 5500);
		flights.put("Bangalore", 7000);
		flights.put("Chennai", 6500);
		flights.put("Vizag", 4500);
		flights.put("Nagpur", 4500);
		flights.put("Kolkata", 7000);

		Integer min = Collections.min(flights.values());

		for(Map.Entry<String, Integer> entry : flights.entrySet())
		{
			if(entry.getValue().equals(min))
			{
				IO.println("Hyderabad to "+entry.getKey()+" flight cost is :"+entry.getValue());
			}
		}
	}
}

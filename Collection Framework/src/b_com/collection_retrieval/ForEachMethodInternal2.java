package b_com.collection_retrieval;

import java.util.Vector;
import java.util.function.Consumer;

public class ForEachMethodInternal2 {

	public static void main(String[] args) 
	{
		Vector<String> listOfCity = new Vector<>();
		
		listOfCity.add("Hyderabad");
		listOfCity.add("Kolkata");
		listOfCity.add("Pune");
		listOfCity.add("Indore");
		listOfCity.add("Mumbai");

		//Lambda
		Consumer<String> cons = city -> IO.println(city);
	
		listOfCity.forEach(cons);
	}
}
